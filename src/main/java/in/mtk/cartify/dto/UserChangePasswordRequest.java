package in.mtk.cartify.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserChangePasswordRequest {

    @NotBlank(message = "Old Password Cannot Be Blank")
    @Size(message = "Old Password Must Be At Least 8 Length",min = 8)
    private String oldPassword;

    @NotBlank(message = "New Password Cannot Be Blank")
    @Size(message = "New Password Must Be At Least 8 Length",min = 8)
    private String newPassword;
}
