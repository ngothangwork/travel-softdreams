package dev.thangngo.travelsoftdream.services.impl;

import dev.thangngo.travelsoftdream.dtos.request.UserCreateRequest;
import dev.thangngo.travelsoftdream.dtos.response.UserResponse;
import dev.thangngo.travelsoftdream.entities.User;
import dev.thangngo.travelsoftdream.enums.ErrorCode;
import dev.thangngo.travelsoftdream.enums.UserRole;
import dev.thangngo.travelsoftdream.exceptions.AppException;
import dev.thangngo.travelsoftdream.mapper.UserMapper;
import dev.thangngo.travelsoftdream.repositories.UserRepository;
import dev.thangngo.travelsoftdream.services.UserService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponse createUser(UserCreateRequest userCreateRequest) {
        String email = userCreateRequest.getEmail();
        if (userRepository.findByEmail(email).isPresent()) {
           throw new AppException(ErrorCode.USER_IS_EXISTED);
        }

        User user = userMapper.toUser(userCreateRequest);
        user.setPasswordHash(userCreateRequest.getPassword());
        user.setCreatedAt(Instant.now());
        user.setRole(UserRole.USER);
        userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public UserResponse getUserById(UUID userId) {
        return userRepository.getUserById(userId)
                .map(userMapper::toUserResponse)
                .orElse(null);
    }

    @Override
    public UserResponse getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::toUserResponse)
                .orElse(null);
    }

    @Override
    public UserResponse updateUser(UUID userId, UserCreateRequest userCreateRequest) {
        if(userRepository.getUserById(userId).isEmpty()){
            throw new AppException(ErrorCode.USER_NOT_FOUND);
        }

        User user = userMapper.toUser(userCreateRequest);
        user.setId(userId);
        userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public void deleteUser(UUID userId) {
        if(userRepository.getUserById(userId).isEmpty()){
            throw new AppException(ErrorCode.USER_NOT_FOUND);
        }

        userRepository.deleteById(userId);

    }
}
