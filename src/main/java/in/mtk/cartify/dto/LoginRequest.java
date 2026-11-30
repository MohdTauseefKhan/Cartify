package in.mtk.cartify.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @Email(message = "Invalid Email")
    @NotBlank(message = "Email Cannot Be Blank")
    private String email;

    @NotBlank(message = "Password Cannot Be Blank")
    @Size(message = "Password Must Be At Least 8 Length",min = 8)
    private String password;
}
