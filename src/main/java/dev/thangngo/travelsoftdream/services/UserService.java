package dev.thangngo.travelsoftdream.services;

import dev.thangngo.travelsoftdream.dtos.request.UserCreateRequest;
import dev.thangngo.travelsoftdream.dtos.response.UserResponse;

import java.util.UUID;

public interface UserService {
    UserResponse createUser(UserCreateRequest userCreateRequest);
    UserResponse getUserById(UUID userId);
    UserResponse getUserByEmail(String email);
    UserResponse updateUser(UUID userId, UserCreateRequest userCreateRequest);
    void deleteUser(UUID userId);
}
