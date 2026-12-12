package in.mtk.cartify.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AddressRequest {

    @NotBlank(message = "Name Cannot Be Empty")
    private String fullName;
    @NotBlank(message = "Phone No Cannot Be Empty")
    private String  phone;
    @NotBlank(message = "Street Cannot Be Empty")
    private String street;
    @NotBlank(message = "City Cannot Be Empty")
    private String city;
    @NotBlank(message = "State Cannot Be Empty")
    private String state;
    @NotBlank(message = "Pincode Cannot Be Empty")
    private String  pinCode;
    @NotBlank(message = "Country Cannot Be Empty")
    private String country;
}
