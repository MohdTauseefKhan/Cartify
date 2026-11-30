package in.mtk.cartify.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CategoryRequest {

        @NotBlank(message = "Category Name Cannot Be Blank")
        private String name;
}
