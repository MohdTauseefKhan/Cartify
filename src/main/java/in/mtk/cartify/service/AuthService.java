package in.mtk.cartify.service;

import in.mtk.cartify.dto.LoginResponse;
import in.mtk.cartify.dto.RegisterRequest;
import in.mtk.cartify.dto.RegisterResponse;
import in.mtk.cartify.entity.User;
import in.mtk.cartify.mapper.UserMapper;
import in.mtk.cartify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public RegisterResponse register(RegisterRequest registerRequest) {
        User user = userMapper.registerRequestToUser(registerRequest);
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return userMapper.userToUserResponse(user);
    }

    public LoginResponse login(UserDetails userDetails) {
        String token = jwtService.generateToken(userDetails);
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(token);
        return loginResponse;
    }
}
