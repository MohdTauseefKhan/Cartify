package in.mtk.cartify.service;

import in.mtk.cartify.dto.OrderResponse;
import in.mtk.cartify.entity.*;
import in.mtk.cartify.enums.OrderStatus;
import in.mtk.cartify.enums.PaymentMode;
import in.mtk.cartify.enums.PaymentStatus;
import in.mtk.cartify.exception.EmptyCartException;
import in.mtk.cartify.exception.InvalidQuantityRequest;
import in.mtk.cartify.exception.ResourceNotFoundException;
import in.mtk.cartify.mapper.AddressMapper;
import in.mtk.cartify.mapper.OrderMapper;
import in.mtk.cartify.repository.AddressRepository;
import in.mtk.cartify.repository.CartRepository;
import in.mtk.cartify.repository.OrderRepository;
import in.mtk.cartify.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;
    private final UserService userService;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final ProductRepository productRepository;

    @Transactional
    public OrderResponse createOrder(Long userId, PaymentMode paymentMode) {
        Address address = addressRepository.findByUserIdAndIsDefaultTrueAndIsActiveTrue(userId);

        if (address==null) throw new ResourceNotFoundException("Add Default Address");

        Cart userCart = cartRepository.findByUserIdWithLock(userId).orElseThrow(
                ()->new ResourceNotFoundException("Cart Not Found")
        );

        List<CartItem> cartItems = userCart.getCartItems();


        if (cartItems.isEmpty()){
            throw new EmptyCartException("Cart Is Empty");
        }

        List<Long> productIds = cartItems.stream()
                .map(cartItem -> cartItem.getProduct().getId())
                .sorted()
                .toList();

        List<Product> products = productRepository.findAllWithLock(productIds);
        Map<Long, Product> lockedProducts = products.stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        for (CartItem cartItem:cartItems){

            Product product = lockedProducts.get(cartItem.getProduct().getId());

            if (product == null) {
                throw new ResourceNotFoundException("Product Not Found");
            }

            if (!product.isActive()) {
                throw new ResourceNotFoundException(product.getName() + " Not Found");
            }

            if (product.getStock() < cartItem.getQuantity()) {
                throw new InvalidQuantityRequest(
                        product.getName() + " Requested Quantity Exceeds Current Stock"
                );
            }
        }

        ShippingAddress shippingAddress = addressMapper.toShippingAddress(address);

        Order order = new Order();

        order.setUser(userService.getUserById(userId));
        order.setPaymentMode(paymentMode);
        order.setPaymentStatus(PaymentStatus.PENDING);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setShippingAddressSnapshot(shippingAddress);

        cartItems
                .forEach(
                        cartItem -> {
                            OrderItem orderItem = new OrderItem();
                            orderItem.setProduct(cartItem.getProduct());
                            orderItem.setProductName(cartItem.getProduct().getName());
                            orderItem.setQuantity(cartItem.getQuantity());
                            orderItem.setPriceAtPurchase(cartItem.getProduct().getPrice());

                            orderItem.setSubTotal(
                                    cartItem.getProduct().getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()))
                                            .setScale(2,RoundingMode.HALF_UP)
                            );

                            Product product = lockedProducts.get(cartItem.getProduct().getId());
                            product.setStock(product.getStock() - cartItem.getQuantity());
                            order.addItem(orderItem);
                        }
                        );

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItem orderItem: order.getOrderItems()){
            totalAmount = totalAmount.add(orderItem.getSubTotal());
        }
        order.setTotalAmount(totalAmount);

        userCart.getCartItems().clear();
        userCart.setUpdatedAt(LocalDateTime.now());

        orderRepository.save(order);

        return orderMapper.toOrderResponse(order);
    }

    public List<OrderResponse> getAllOrders(Long userId) {
        List<Order> orders = orderRepository.findAllByUserId(userId);

        return orders.stream()
                .map(orderMapper::toOrderResponse)
                .toList();
    }
}
