package com.gggrucha.userservice.user;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserDTO userDTO);
    UserDTO toDTO(User user);
    User toUser(CreateUserRequest createUserRequest);
}