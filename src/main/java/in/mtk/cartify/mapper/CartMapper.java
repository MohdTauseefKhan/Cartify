package in.mtk.cartify.mapper;

import in.mtk.cartify.entity.CartItem;
import in.mtk.cartify.dto.CartItemResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartMapper {

    @Mapping(target = "subTotal", ignore = true)
    @Mapping(target = "productResponse", source = "product")
    @Mapping(target = "productResponse.categoryName", source = "product.category.name")
    CartItemResponse toCartItemResponse(CartItem cartItem);
}
