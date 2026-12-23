package com.gggrucha.userservice.user;

public record CreateUserRequest(
        String email,
        String username,
        String password
) { }