package in.mtk.cartify.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Setter
@Getter
public class ShippingAddress {

    @Column(nullable = false)
    private String street;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private String state;
    @Column(nullable = false)
    private String  pinCode;
    @Column(nullable = false)
    private String country;
}
