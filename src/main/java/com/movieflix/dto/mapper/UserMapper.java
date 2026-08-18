package com.movieflix.dto.mapper;


import com.movieflix.dto.request.UserRequest;
import com.movieflix.dto.response.UserResponse;
import com.movieflix.entity.User;
import jdk.jfr.Unsigned;

@Unsigned
public class UserMapper {

    public static User toUser(UserRequest request){
        return User
                .builder()
                .name(request.name())
                .email(request.email())
                .password(request.password())
                .build();
    }

    public static UserResponse toUserResponse(User user){
        return UserResponse
                .builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

}
