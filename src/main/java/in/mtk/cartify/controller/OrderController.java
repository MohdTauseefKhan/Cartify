package in.mtk.cartify.controller;

import in.mtk.cartify.entity.CustomUserDetails;
import in.mtk.cartify.enums.PaymentMode;
import in.mtk.cartify.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping()
    public ResponseEntity<String> createOrder(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @RequestParam(required = true) PaymentMode paymentMode
            ){
        orderService.createOrder(customUserDetails.getId(),paymentMode);
        return ResponseEntity.status(HttpStatus.CREATED).body("Order Created");
    }
}
