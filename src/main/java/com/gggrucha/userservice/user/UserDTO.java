package com.gggrucha.userservice.user;

public record UserDTO (
        String username,
        String email,
        String password ) {
}