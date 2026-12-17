package in.mtk.cartify.service;

import in.mtk.cartify.dto.ProductUpdateRequest;
import in.mtk.cartify.entity.*;
import in.mtk.cartify.enums.OrderStatus;
import in.mtk.cartify.enums.PaymentMode;
import in.mtk.cartify.enums.PaymentStatus;
import in.mtk.cartify.exception.EmptyCartException;
import in.mtk.cartify.exception.InvalidQuantityRequest;
import in.mtk.cartify.exception.ResourceNotFoundException;
import in.mtk.cartify.mapper.AddressMapper;
import in.mtk.cartify.repository.AddressRepository;
import in.mtk.cartify.repository.CartRepository;
import in.mtk.cartify.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;
    private final UserService userService;
    private final OrderRepository orderRepository;

    @Transactional
    public void createOrder(Long userId, PaymentMode paymentMode) {
        Address address = addressRepository.findByUserIdAndIsDefaultTrueAndIsActiveTrue(userId);

        if (address==null) throw new ResourceNotFoundException("Add Default Address");

        Cart userCart = cartRepository.findByUserId(userId).orElseThrow(
                ()->new ResourceNotFoundException("Cart Not Found")
        );

        List<CartItem> cartItems = userCart.getCartItems();

        if (cartItems.isEmpty()){
            throw new EmptyCartException("Cart Is Empty");
        }

        for (CartItem cartItem:cartItems){

            if(cartItem.getProduct().getStock()<cartItem.getQuantity()){
                throw new InvalidQuantityRequest(cartItem.getProduct().getName()+" Requested Quantity Exceeds Current Stock");
            } else if (!cartItem.getProduct().isActive()) {
                throw new ResourceNotFoundException(cartItem.getProduct().getName()+" Not Found");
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

                            Product product = cartItem.getProduct();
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
    }
}
