package in.mtk.cartify.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String password;

    private String name;

    private String role;
    private LocalDateTime createdAt;

    @OneToMany
    private List<Address> addresses = new ArrayList<>();

}
