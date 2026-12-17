package in.mtk.cartify.mapper;

import in.mtk.cartify.dto.AddressRequest;
import in.mtk.cartify.dto.AddressResponse;
import in.mtk.cartify.entity.Address;
import in.mtk.cartify.entity.ShippingAddress;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    
    @Mapping(target = "default", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "id", ignore = true)
    Address addressRequestToAddress(AddressRequest addressRequest);

    AddressResponse addressToAddressResponse(Address address);


    @Mapping(target = "user", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "default", ignore = true)
    @Mapping(target = "active", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateAddress(AddressRequest addressRequest, @MappingTarget Address address);

    ShippingAddress toShippingAddress(Address address);
}
