package com.library.libraryProject.dto;

import com.library.libraryProject.model.Role;
import com.library.libraryProject.model.User;

public record UserResponse(Long id, String username, String email, Role role) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole());
    }
}
