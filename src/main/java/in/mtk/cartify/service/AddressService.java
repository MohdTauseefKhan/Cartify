package in.mtk.cartify.service;

import in.mtk.cartify.dto.AddressRequest;
import in.mtk.cartify.dto.AddressResponse;
import in.mtk.cartify.entity.Address;
import in.mtk.cartify.entity.User;
import in.mtk.cartify.exception.ResourceNotFoundException;
import in.mtk.cartify.mapper.AddressMapper;
import in.mtk.cartify.repository.AddressRepository;
import in.mtk.cartify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final UserRepository userRepository;
    private final AddressMapper addressMapper;
    private final AddressRepository addressRepository;

    @Transactional
    public AddressResponse addAddress(Long userId, AddressRequest request) {
        User user = userRepository.findByIdAndEnabledTrue(userId).orElseThrow(
                ()->new ResourceNotFoundException("User Not Found")
        );

        Address address = addressMapper.addressRequestToAddress(request);
        address.setUser(user);

        address.setDefault(!addressRepository.existsByUserIdAndIsActiveTrue(userId));
        addressRepository.save(address);
        return addressMapper.addressToAddressResponse(address);
    }


    public List<AddressResponse> getAllAddresses(Long userId) {
        List<Address> addresses = addressRepository.findAllByUserIdAndIsActiveTrue(userId);
        return addresses.stream()
                .map(addressMapper::addressToAddressResponse)
                .toList();
    }

    public AddressResponse getAddressById(Long userId, Long id) {
        Address address = addressRepository.findByIdAndUserIdAndIsActiveTrue(id,userId).orElseThrow(
                ()->new ResourceNotFoundException("Address Not Found")
        );

        return addressMapper.addressToAddressResponse(address);
    }


    @Transactional
    public AddressResponse updateAddressById(Long userId, Long addressId, AddressRequest addressRequest) {
        Address address = addressRepository.findByIdAndUserIdAndIsActiveTrue(addressId,userId).orElseThrow(
                ()->new ResourceNotFoundException("Address Not Found")
        );

        addressMapper.updateAddress(addressRequest,address);

        return addressMapper.addressToAddressResponse(address);
    }

    @Transactional
    public void deleteAddressById(Long userId, Long addressId) {
        List<Address> addresses = addressRepository.findAllByUserIdAndIsActiveTrue(userId);

        Address addressForDeletion = addresses.stream()
                .filter(address -> address.getId().equals(addressId))
                .findFirst()
                .orElseThrow(()->new ResourceNotFoundException("Address Not Found"));

        if (addressForDeletion.isDefault()){
            Address randomAddress = addresses.stream()
                    .filter(address -> !address.isDefault())
                    .findAny()
                    .orElse(null);
            if (randomAddress==null){
                addressForDeletion.setActive(false);
                addressForDeletion.setDefault(false);
                return;
            }

            randomAddress.setDefault(true);
            addressForDeletion.setActive(false);
            addressForDeletion.setDefault(false);
        }else {
            addressForDeletion.setActive(false);
            addressForDeletion.setDefault(false);
        }
    }

    @Transactional
    public void setDefaultById(Long userId, Long addressId) {
        Address address = addressRepository.findByIdAndUserIdAndIsActiveTrue(addressId,userId).orElseThrow(
                ()->new ResourceNotFoundException("Address Not Found")
        );

        Address defaultAddress = addressRepository.findByUserIdAndIsDefaultTrueAndIsActiveTrue(userId);

        if (defaultAddress!=null)   defaultAddress.setDefault(false);

        address.setDefault(true);
    }
}
