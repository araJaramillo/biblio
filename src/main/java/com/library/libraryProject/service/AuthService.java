package com.library.libraryProject.service;

import com.library.libraryProject.dto.RegisterRequest;
import com.library.libraryProject.dto.UserResponse;
import com.library.libraryProject.exception.ConflictException;
import com.library.libraryProject.model.Role;
import com.library.libraryProject.model.User;
import com.library.libraryProject.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request) {
        String username = request.username().trim();
        String email = request.email().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("Email already registered");
        }
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new ConflictException("Username already taken");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.USER);

        return UserResponse.from(userRepository.save(user));
    }
}