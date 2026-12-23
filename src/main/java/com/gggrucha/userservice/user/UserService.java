package com.gggrucha.userservice.user;

import com.gggrucha.userservice.user.exceptions.UserAlreadyExistsException;
import com.gggrucha.userservice.user.exceptions.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserDTO getByEmail(String email) {
        return userMapper.userToDTO(userRepository.getByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email: " + email + " not found")));
    }

    public UserDTO create(CreateUserRequest createUserRequest) {
        User user = userMapper.createUserRequestToUser(createUserRequest);
        if (userRepository.getByEmail(user.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("User with email: " + user.getEmail() + " already exists");
        }
        return userMapper.userToDTO(userRepository.create(user));
    }

    public UserDTO update(String email, UserDTO updatedUserDTO) {
        User user = userRepository.getByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email: " + updatedUserDTO.email() + " not found"));
        user.updateInfo(userMapper.dtoToUser(updatedUserDTO));
        return userMapper.userToDTO(user);
    }

    public void delete(UserDTO userDTOtoDelete) {
        User user = userMapper.dtoToUser(getByEmail(userDTOtoDelete.email()));
        userRepository.delete(user);
    }
}