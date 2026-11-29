package in.mtk.cartify.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserChangePasswordRequest {
    private String oldPassword;
    private String newPassword;
}
