package com.example.userService.mapper;

import com.example.userService.dto.UserRequestDTO;
import com.example.userService.dto.UserResponseDTO;
import com.example.userService.entity.User;
import lombok.*;

@Data
@AllArgsConstructor
public class UserMapper {

    public static UserRequestDTO toRequestDTO(User user) {
        if (user == null) return null;

        return new UserRequestDTO(
                user.getUsername(),
                user.getEmail(),
                user.getPasswordHash(),
                user.getDescription(),
                user.getProfileImgUrl()
        );
    }

    public static UserResponseDTO toResponseDTO(User user) {
        if (user == null) return null;

        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getDescription(),
                user.getProfileImgUrl()
        );
    }

    public static User toEntity(UserRequestDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPasswordHash(dto.getPassword());
        user.setDescription(dto.getDescription());
        user.setProfileImgUrl(dto.getProfileImgUrl());
        return user;
    }
}