package in.mtk.cartify.controller;

import in.mtk.cartify.dto.AddressRequest;
import in.mtk.cartify.dto.AddressResponse;
import in.mtk.cartify.entity.CustomUserDetails;
import in.mtk.cartify.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public ResponseEntity<AddressResponse> addAddress(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @Valid @RequestBody AddressRequest request
            ){
        return ResponseEntity.status(HttpStatus.CREATED).body(addressService.addAddress(customUserDetails.getId(),request));
    }

    @GetMapping
    public ResponseEntity<List<AddressResponse>> getAllAddresses(
            @AuthenticationPrincipal CustomUserDetails customUserDetails
    ){
        return ResponseEntity.ok(addressService.getAllAddresses(customUserDetails.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressResponse> getAddress(
            @AuthenticationPrincipal CustomUserDetails  customUserDetails,
            @PathVariable Long id
    ){
        return ResponseEntity.ok(addressService.getAddressById(customUserDetails.getId(),id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressResponse> updateAddressById(@PathVariable Long id,
                                                             @Valid @RequestBody AddressRequest addressRequest,
                                                             @AuthenticationPrincipal CustomUserDetails customUserDetails
                                                             ){
        return ResponseEntity.ok(
                addressService.updateAddressById(customUserDetails.getId(),id,addressRequest
                ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddressById(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @PathVariable Long id
    ){
        addressService.deleteAddressById(customUserDetails.getId(),id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/default")
    public ResponseEntity<String> setDefaultAddress(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @PathVariable Long id
    ){
        addressService.setDefaultById(customUserDetails.getId(),id);

        return ResponseEntity.ok("Default Set");
    }
}
