package in.mtk.cartify.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Setter
@Getter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer stock;
    private String description;
    private BigDecimal price;
    private boolean active = true;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
