package in.mtk.cartify.mapper;

import in.mtk.cartify.dto.OrderItemResponse;
import in.mtk.cartify.dto.OrderResponse;
import in.mtk.cartify.entity.Order;
import in.mtk.cartify.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = ProductMapper.class)
public interface OrderMapper {


    @Mapping(target = "orderItemResponses", source = "orderItems")
    OrderResponse toOrderResponse(Order order);

    @Mapping(target = "productResponse", source = "product")
    OrderItemResponse toOrderItemResponse(OrderItem orderItem);
}
