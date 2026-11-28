package in.mtk.cartify.service;

import in.mtk.cartify.dto.UserResponse;
import in.mtk.cartify.entity.User;
import in.mtk.cartify.mapper.UserMapper;
import in.mtk.cartify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse getCurrentUser(Long id) {
        User user = userRepository.findById(id).orElseThrow();

        return userMapper.userToUserResponse(user);
    }
}
