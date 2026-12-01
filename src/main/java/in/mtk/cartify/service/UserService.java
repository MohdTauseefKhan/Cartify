package in.mtk.cartify.service;

import in.mtk.cartify.dto.UserChangePasswordRequest;
import in.mtk.cartify.dto.UserResponse;
import in.mtk.cartify.dto.UserUpdateRequest;
import in.mtk.cartify.entity.User;
import in.mtk.cartify.exception.InvalidPasswordException;
import in.mtk.cartify.exception.ResourceNotFoundException;
import in.mtk.cartify.mapper.UserMapper;
import in.mtk.cartify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponse getUserResponseById(Long id) {
        User user = userRepository.findByIdAndEnabledTrue(id).orElseThrow(
                ()->new ResourceNotFoundException("Cannot Find User With Id: "+id)
        );

        return userMapper.userToUserResponse(user);
    }

    public User getUserById(Long id){
        return userRepository.findByIdAndEnabledTrue(id).orElseThrow(
                ()->new ResourceNotFoundException("Cannot Find User With Id: "+id)
        );
    }

    @Transactional
    public UserResponse updateUser(Long userId, UserUpdateRequest userUpdateRequest) {
        User user = getUserById(userId);

        userMapper.updateUserFromUserRequest(userUpdateRequest,user);
        return userMapper.userToUserResponse(user);
    }

    @Transactional
    public void changePassword(Long userId, UserChangePasswordRequest request) {
        User user = getUserById(userId);

        if(passwordEncoder.matches(request.getOldPassword(), user.getPassword())){
            user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        }else {
            throw new InvalidPasswordException("Old Password Is Incorrect");
        }
    }

    @Transactional
    public void deleteUserById(Long id) {
        User user = getUserById(id);

        user.setEnabled(false);
    }
}
