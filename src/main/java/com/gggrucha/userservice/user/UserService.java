package com.gggrucha.userservice.user;

import com.gggrucha.userservice.user.exceptions.UserAlreadyExistsException;
import com.gggrucha.userservice.user.exceptions.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User getByEmail(String email) {
        return userRepository.getByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email: " + email + " not found"));
    }

    public User create(User user) {
        if (userRepository.getByEmail(user.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("User with email: " + user.getEmail() + " already exists");
        }
        return userRepository.create(user);
    }

    public User update(User updatedUser) {
        User user = userRepository.getByEmail(updatedUser.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User with email: " + updatedUser.getEmail() + " not found"));
        user.updateInfo(updatedUser);
        return user;
    }

    public void delete(User userToDelete) {
        User user = getByEmail(userToDelete.getEmail());
        userRepository.delete(user);
    }
}