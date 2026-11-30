package in.mtk.cartify.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @Email(message = "Invalid email")
    @NotBlank(message = "Email Cannot Be Blank")
    private String email;

    @NotBlank(message = "Password Cannot Be Blank")
    @Size(min = 8,message = "Password Must Be At Least 8 Length")
    private String password;

    @NotBlank(message = "Name Cannot Be Blank")
    private String name;
}
