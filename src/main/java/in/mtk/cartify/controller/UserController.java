package in.mtk.cartify.controller;

import in.mtk.cartify.dto.UserChangePasswordRequest;
import in.mtk.cartify.dto.UserResponse;
import in.mtk.cartify.dto.UserUpdateRequest;
import in.mtk.cartify.entity.CustomUserDetails;
import in.mtk.cartify.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(
            @AuthenticationPrincipal CustomUserDetails customUserDetails
            ){
        return ResponseEntity.ok(userService.getUserResponseById(customUserDetails.getId()));
    }


    @PutMapping("/me")
    public ResponseEntity<UserResponse> updateUser(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @Valid @RequestBody UserUpdateRequest userUpdateRequest
            ){
        Long userId = customUserDetails.getId();
        UserResponse userResponse = userService.updateUser(userId,userUpdateRequest);

        return ResponseEntity.ok(userResponse);
    }

    @PutMapping("/me/password")
    public ResponseEntity<String> changePassword(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @Valid @RequestBody UserChangePasswordRequest request
            ){

        Long userId = customUserDetails.getId();
        userService.changePassword(userId,request);

        return ResponseEntity.ok("Password Changed Successfully");
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteUser(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ){
        userService.deleteUserById(userDetails.getId());

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
