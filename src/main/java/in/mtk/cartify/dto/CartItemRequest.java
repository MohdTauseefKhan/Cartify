package in.mtk.cartify.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CartItemRequest {

    @NotNull(message = "Product Id Cannot Be Empty")
    private Long productId;

    @Min(value = 1,message = "Quantity Must Be Greater Than Or Equal To 1")
    private int quantity;
}
