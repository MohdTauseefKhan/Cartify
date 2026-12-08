package in.mtk.cartify.controller;

import in.mtk.cartify.dto.CartItemRequest;
import in.mtk.cartify.dto.CartItemUpdateRequest;
import in.mtk.cartify.dto.CartResponse;
import in.mtk.cartify.entity.CustomUserDetails;
import in.mtk.cartify.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping
    public ResponseEntity<CartResponse> getCart(
            @AuthenticationPrincipal CustomUserDetails user
    ){
        return ResponseEntity.ok(cartService.getCart(user.getId()));
    }

    @PatchMapping("/items/{itemId}")
    public ResponseEntity<CartResponse> updateItemQuantity(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @PathVariable Long itemId,
            @Valid @RequestBody CartItemUpdateRequest cartItemUpdateRequest
    ){
        return ResponseEntity.ok(cartService.updateItemQuantity(
                customUserDetails.getId(),
                itemId,
                cartItemUpdateRequest
        ));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<CartResponse> deleteCartItem(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @PathVariable Long itemId
    ){
        return ResponseEntity.ok(cartService.deleteCartItem(customUserDetails.getId(),itemId));
    }

    @DeleteMapping("/items")
    public ResponseEntity<CartResponse> deleteCart(
            @AuthenticationPrincipal CustomUserDetails customUserDetails
    ){
        return ResponseEntity.ok(cartService.deleteCart(customUserDetails.getId()));
    }
}
