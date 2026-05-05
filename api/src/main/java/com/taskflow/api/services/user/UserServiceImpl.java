package com.taskflow.api.services.user;

import com.taskflow.api.dtos.user.UpdateUserDetailsRequest;
import com.taskflow.api.dtos.user.UserRequest;
import com.taskflow.api.dtos.user.UserResponse;
import com.taskflow.api.entities.User;
import com.taskflow.api.exceptions.ResourceNotFoundException;
import com.taskflow.api.mappers.UserMapper;
import com.taskflow.api.repos.UserRepo;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepo userRepo;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepo userRepo, UserMapper userMapper) {
        this.userRepo = userRepo;
        this.userMapper = userMapper;
    }


    @Override
    public User findUserById(UUID userId) {
        return userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User Not found with id: "+userId,"USER_NOT_FOUND"));
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User user = userRepo.save(userMapper.mapDtoToUser(userRequest));
        return userMapper.mapUserToDto(user);
    }

    @Override
    public UserResponse getUserById(UUID userId) {
        return userMapper.mapUserToDto(findUserById(userId));
    }

    @Override
    public UserResponse updateUserDetails(UUID userId, UpdateUserDetailsRequest userDetailsRequest) {
        User user = findUserById(userId);
        user.setFirstName(Objects.requireNonNullElse(userDetailsRequest.firstName(),user.getFirstName()));
        user.setMiddleName(Objects.requireNonNullElse(userDetailsRequest.middleName(),user.getMiddleName()));
        user.setLastName(Objects.requireNonNullElse(userDetailsRequest.lastName(),user.getLastName()));
        user.setEmail(Objects.requireNonNullElse(userDetailsRequest.email(),user.getEmail()));
        return  userMapper.mapUserToDto(userRepo.save(user));
    }

    @Override
    public void deleteUser(UUID userId) {
        userRepo.delete(findUserById(userId));
    }
}
