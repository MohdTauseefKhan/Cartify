package in.mtk.cartify.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserUpdateRequest {

    @NotBlank(message = "Name Cannot Be Blank")
    private String name;
}
