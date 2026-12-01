package in.mtk.cartify.controller;

import in.mtk.cartify.dto.CartItemRequest;
import in.mtk.cartify.entity.CustomUserDetails;
import in.mtk.cartify.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    @PostMapping("/items")
    public ResponseEntity<String> addProduct(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @Valid @RequestBody CartItemRequest cartItemRequest
            ){
        cartService.addProductToCart(customUserDetails.getId(),cartItemRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body("Product Added");
    }
}
