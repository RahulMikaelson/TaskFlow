package com.taskflow.api.mappers;

import com.taskflow.api.dtos.user.UserRequest;
import com.taskflow.api.dtos.user.UserResponse;
import com.taskflow.api.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User mapDtoToUser(UserRequest userRequest);
    UserResponse mapUserToDto(User user);
}
