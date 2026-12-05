package in.mtk.cartify.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class CartResponse {
    private List<CartItemResponse> cartItemResponses = new ArrayList<>();
    private BigDecimal total;
}
