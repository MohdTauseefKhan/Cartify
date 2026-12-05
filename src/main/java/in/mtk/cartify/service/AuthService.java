package in.mtk.cartify.service;

import in.mtk.cartify.dto.LoginResponse;
import in.mtk.cartify.dto.RegisterRequest;
import in.mtk.cartify.dto.RegisterResponse;
import in.mtk.cartify.entity.Cart;
import in.mtk.cartify.entity.Role;
import in.mtk.cartify.entity.User;
import in.mtk.cartify.exception.ResourceAlreadyExistsException;
import in.mtk.cartify.mapper.UserMapper;
import in.mtk.cartify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    private final RoleService roleService;

    @Transactional
    public RegisterResponse register(RegisterRequest registerRequest) {

        if(userRepository.existsByEmail(registerRequest.getEmail())){
            throw new ResourceAlreadyExistsException("Email Already Exists");
        }

        User user = userMapper.registerRequestToUser(registerRequest);
        Role role = roleService.getRoleById(1L);
        Cart cart = new Cart();

        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(role);
        user.setCart(cart);
        cart.setUser(user);

        userRepository.save(user);

        return userMapper.userToRegisterResponse(user);
    }

    public LoginResponse login(UserDetails userDetails) {
        String token = jwtService.generateToken(userDetails);
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(token);
        return loginResponse;
    }
}
