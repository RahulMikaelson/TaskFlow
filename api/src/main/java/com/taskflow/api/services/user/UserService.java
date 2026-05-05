package com.taskflow.api.services.user;


import com.taskflow.api.dtos.user.UpdateUserDetailsRequest;
import com.taskflow.api.dtos.user.UserRequest;
import com.taskflow.api.dtos.user.UserResponse;
import com.taskflow.api.entities.User;

import java.util.UUID;

public interface UserService {
    User findUserById(UUID userId);

    UserResponse createUser(UserRequest userRequest);

    UserResponse getUserById(UUID userId);

    UserResponse updateUserDetails(UUID userId, UpdateUserDetailsRequest userDetailsRequest);

    void deleteUser(UUID userId);
}
