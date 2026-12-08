package in.mtk.cartify.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemUpdateRequest {
    @Min(value = 1,message = "Quantity Must Be Greater Than Or Equal To 1")
    private int quantity;
}
