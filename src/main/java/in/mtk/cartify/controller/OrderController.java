package in.mtk.cartify.controller;

import in.mtk.cartify.dto.CreateOrderRequest;
import in.mtk.cartify.dto.OrderResponse;
import in.mtk.cartify.entity.CustomUserDetails;
import in.mtk.cartify.enums.PaymentMode;
import in.mtk.cartify.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping()
    public ResponseEntity<OrderResponse> createOrder(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @Valid @RequestBody CreateOrderRequest createOrderRequest
            ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body( orderService.createOrder(customUserDetails.getId(),createOrderRequest.getPaymentMode()));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getOrderHistory(
            @AuthenticationPrincipal CustomUserDetails customUserDetails
    ){
        return ResponseEntity.ok(orderService.getAllOrders(customUserDetails.getId()));
    }
}
