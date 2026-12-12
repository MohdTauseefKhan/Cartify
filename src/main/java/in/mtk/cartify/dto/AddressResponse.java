package in.mtk.cartify.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AddressResponse {
    private Long id;
    private String fullName;
    private String  phone;
    private String street;
    private String city;
    private String state;
    private String  pinCode;
    private String country;
    private boolean isDefault;
}
