package in.mtk.cartify.dto;


import in.mtk.cartify.entity.Product;
import lombok.Getter;
import lombok.Setter;


import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemResponse {

    private ProductResponse productResponse;
    private int quantity;
    private BigDecimal priceAtPurchase;
    private BigDecimal subTotal;
    private String productName;
}
