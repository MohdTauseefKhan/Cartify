package in.mtk.cartify.mapper;

import in.mtk.cartify.dto.RegisterRequest;
import in.mtk.cartify.dto.RegisterResponse;
import in.mtk.cartify.dto.UserResponse;
import in.mtk.cartify.dto.UserUpdateRequest;
import in.mtk.cartify.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "createdAt",ignore = true)
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "role",ignore = true)
    User registerRequestToUser(RegisterRequest registerRequest);

    RegisterResponse userToRegisterResponse(User user);

    UserResponse userToUserResponse(User user);

    @Mapping(target = "role", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromUserRequest(UserUpdateRequest userUpdateRequest, @MappingTarget User user);
}
