package dev.thangngo.travelsoftdream.mapper;

import dev.thangngo.travelsoftdream.dtos.request.UserCreateRequest;
import dev.thangngo.travelsoftdream.dtos.request.UserUpdateRequest;
import dev.thangngo.travelsoftdream.dtos.response.UserResponse;
import dev.thangngo.travelsoftdream.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateRequest userCreateRequest);
    User toUser(UserUpdateRequest userUpdateRequest);
    UserResponse toUserResponse(User user);
}
