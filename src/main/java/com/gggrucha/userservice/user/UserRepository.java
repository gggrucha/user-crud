package com.gggrucha.userservice.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final Set<User> users = new HashSet<>();

    public Optional<User> getByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findAny();
    }

    public User create(User user) {
        users.add(user);
        return user;
    }

    public void delete(User user) {
        users.remove(user);
    }
}