package in.mtk.cartify.dto;



import in.mtk.cartify.entity.ShippingAddress;
import in.mtk.cartify.enums.OrderStatus;
import in.mtk.cartify.enums.PaymentMode;
import in.mtk.cartify.enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class OrderResponse {
    private Long id;
    private List<OrderItemResponse> orderItemResponses = new ArrayList<>();
    private BigDecimal totalAmount;
    private ShippingAddress shippingAddressSnapshot;
    private OrderStatus orderStatus;
    private PaymentStatus paymentStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private PaymentMode paymentMode;
}
