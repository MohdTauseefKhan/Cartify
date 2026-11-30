package in.mtk.cartify.dto;



import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class ProductUpdateRequest {
    private String name;
    private String description;
    private BigDecimal price;

    @Min(value = 1,message = "Minimum Stock Must Be Minimum 1")
    private Integer stock;

    private Long categoryId;
}
