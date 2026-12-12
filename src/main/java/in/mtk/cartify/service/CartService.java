package in.mtk.cartify.service;

import in.mtk.cartify.dto.CartItemRequest;
import in.mtk.cartify.dto.CartItemResponse;
import in.mtk.cartify.dto.CartItemUpdateRequest;
import in.mtk.cartify.dto.CartResponse;
import in.mtk.cartify.entity.*;
import in.mtk.cartify.exception.InvalidQuantityRequest;
import in.mtk.cartify.exception.ResourceNotFoundException;
import in.mtk.cartify.mapper.CartMapper;
import in.mtk.cartify.repository.CartRepository;
import in.mtk.cartify.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartMapper cartMapper;

    @Transactional
    public void addProductToCart(Long userId,CartItemRequest cartItemRequest) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(
                () -> new ResourceNotFoundException("Cart Not Found")
        );

        Product product = productRepository.findByIdAndActiveTrue(cartItemRequest.getProductId()).orElseThrow(
                () -> new ResourceNotFoundException("Product Not Found")
        );

        if (cartItemRequest.getQuantity() <= 0) {
            throw new InvalidQuantityRequest("Quantity must be greater than zero");
        }

        List<CartItem> cartItems = cart.getCartItems();

        CartItem existingCartItem = cartItems.stream()
                .filter(item->
                        item.getProduct().getId().equals(product.getId())
                        )
                .findFirst()
                .orElse(null);

        int currentQuantity = existingCartItem == null?
                0:existingCartItem.getQuantity();

        int newQuantity = currentQuantity + cartItemRequest.getQuantity();

        if(newQuantity>product.getStock()){
            throw new InvalidQuantityRequest("Requested Quantity Exceeds Current Stock");
        }

        if(existingCartItem!=null){
            existingCartItem.setQuantity(newQuantity);
        }else {
            CartItem cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(cartItemRequest.getQuantity());

            cartItems.add(cartItem);
        }

    }

    public CartResponse getCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(()->new ResourceNotFoundException("Cart Not Found"));
        List<CartItemResponse> cartItemResponses = cart.getCartItems().stream()
                .map(cartMapper::toCartItemResponse)
                .toList();

        return calculateTotalAndSubtotal(cartItemResponses);
    }

    @Transactional
    public CartResponse updateItemQuantity(Long userId, Long itemId, CartItemUpdateRequest request) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(
                ()-> new ResourceNotFoundException("Cart Not Found")
        );

        CartItem existingCartItem = cart.getCartItems()
                .stream()
                .filter(item->
                        item.getId().equals(itemId)
                        )
                .findFirst()
                .orElseThrow(()->new ResourceNotFoundException("Cart Item Not Found"));

        if (request.getQuantity()>existingCartItem.getProduct().getStock()){
            throw new InvalidQuantityRequest("Requested Quantity Exceeds Current Stock");
        }

        existingCartItem.setQuantity(request.getQuantity());
        cart.setUpdatedAt(LocalDateTime.now());

        List<CartItemResponse> cartItemResponses = cart.getCartItems()
                .stream()
                .map(cartMapper::toCartItemResponse)
                .toList();

        return calculateTotalAndSubtotal(cartItemResponses);

    }

    public CartResponse calculateTotalAndSubtotal(List<CartItemResponse> cartItemResponses){
        BigDecimal subTotal= BigDecimal.ZERO;
        BigDecimal total = BigDecimal.ZERO;
        List<CartItemResponse> activeCartItems = cartItemResponses.stream()
                .filter(item->item.getProductResponse().isActive())
                .toList();

        for(CartItemResponse cartItemResponse: activeCartItems){
            subTotal = cartItemResponse.getProductResponse().getPrice()
                    .multiply(BigDecimal.valueOf(cartItemResponse.getQuantity()))
                    .setScale(2, RoundingMode.HALF_UP);

            cartItemResponse.setSubTotal(subTotal);
            total=total.add(subTotal);
        }


        CartResponse cartResponse = new CartResponse();
        cartResponse.setCartItemResponses(cartItemResponses);
        cartResponse.setTotal(total);

        return cartResponse;
    }

    @Transactional
    public CartResponse deleteCartItem(Long userId, Long itemId) {

        Cart cart = cartRepository.findByUserId(userId).orElseThrow(
                ()->new ResourceNotFoundException("Cart Not Found")
        );

        CartItem existingCartItem = cart.getCartItems().stream()
                .filter(item->item.getId().equals(itemId))
                .findFirst()
                .orElseThrow(()->new ResourceNotFoundException("Cart Item Not Found"));

        cart.getCartItems().remove(existingCartItem);
        existingCartItem.setCart(null);
        cart.setUpdatedAt(LocalDateTime.now());

        List<CartItemResponse> cartItemResponses = cart.getCartItems().stream()
                .map(cartMapper::toCartItemResponse)
                .toList();

        return calculateTotalAndSubtotal(cartItemResponses);

    }

    @Transactional
    public CartResponse deleteCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(
                ()->new ResourceNotFoundException("Cart Not Found")
        );

        List<CartItem> cartItems = cart.getCartItems();
        cart.getCartItems().removeAll(cart.getCartItems());
        cart.setUpdatedAt(LocalDateTime.now());

        cartItems
                .forEach(cartItem -> cartItem.setCart(null));

        CartResponse cartResponse = new CartResponse();
        cartResponse.setCartItemResponses(List.of());
        cartResponse.setTotal(BigDecimal.valueOf(0));
        return cartResponse;
    }
}
