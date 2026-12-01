package in.mtk.cartify.service;

import in.mtk.cartify.dto.CartItemRequest;
import in.mtk.cartify.entity.Cart;
import in.mtk.cartify.entity.User;
import in.mtk.cartify.repository.CartRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;

    public void addProductToCart(Long userId,CartItemRequest cartItemRequest) {
        Optional<Cart> cart = cartRepository.findByUserId(userId);

        if (cart.isPresent()){

        }
    }
}
