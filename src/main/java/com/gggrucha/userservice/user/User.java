package com.gggrucha.userservice.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User {
    private String username;
    @EqualsAndHashCode.Include
    private String email;
    private String password;

    public void updateInfo(User updatedUser) {
        if (updatedUser.getUsername() != null) {
            username = updatedUser.getUsername();
        }
        if (updatedUser.getPassword() != null) {
            password = updatedUser.getPassword();
        }
    }
}