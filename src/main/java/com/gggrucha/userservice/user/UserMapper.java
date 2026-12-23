package com.gggrucha.userservice.user;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User dtoToUser(UserDTO userDTO);
    UserDTO userToDTO(User user);
    User createUserRequestToUser(CreateUserRequest createUserRequest);
}