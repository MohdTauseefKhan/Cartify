package in.mtk.cartify.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class ProductRequest {

    @NotBlank(message = "Product Name Cannot be Empty")
    private String name;

    @NotBlank(message = "Product Description Cannot be Empty")
    private String description;

    @NotNull(message = "Product Price Cannot be Empty")
    @Positive(message = "Product Price Cannot be 0 Or Negative")
    private BigDecimal price;

    @NotNull(message = "Product Stock Cannot be Empty")
    @Min(value = 1,message = "Minimum Stock Must Be Minimum 1")
    private Integer stock;

    @NotNull(message = "Product Category Cannot be Empty")
    private Long categoryId;
}
