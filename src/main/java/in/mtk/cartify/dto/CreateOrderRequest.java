package in.mtk.cartify.dto;

import in.mtk.cartify.enums.PaymentMode;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateOrderRequest {

    @NotNull
    private PaymentMode paymentMode;
}
