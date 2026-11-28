package in.mtk.cartify.mapper;

import in.mtk.cartify.dto.RegisterRequest;
import in.mtk.cartify.dto.RegisterResponse;
import in.mtk.cartify.dto.UserResponse;
import in.mtk.cartify.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "createdAt",ignore = true)
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "role",ignore = true)
    User registerRequestToUser(RegisterRequest registerRequest);

    RegisterResponse userToRegisterResponse(User user);

    UserResponse userToUserResponse(User user);
}
