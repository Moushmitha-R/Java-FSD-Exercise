package com.access.user.service;

import com.access.user.DTO.RegisterRequest;
import com.access.user.DTO.UpdateUserRequest;
import com.access.user.DTO.UserResponse;
import com.access.user.common.exception.DuplicateEmailException;
import com.access.user.common.exception.ResourceNotFoundException;
import com.access.user.model.user;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class UserService {

    // Temporary in-memory storage. Data is lost when the application stops.
    private final List<user> users = new ArrayList<>();

    private final PasswordEncoder passwordEncoder;
    private int nextId = 1;

    public UserService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.getEmail());

        boolean emailExists = users.stream()
                .anyMatch(user -> user.getEmail().equalsIgnoreCase(email));

        if (emailExists) {
            throw new DuplicateEmailException("An account with this email already exists");
        }

        user user = new user(
                nextId++,
                request.getFirstName().trim(),
                request.getLastName().trim(),
                email,
                passwordEncoder.encode(request.getPassword()),
                request.getMobileNumber()
        );

        users.add(user);
        return toResponse(user);
    }

    public List<UserResponse> getAllUsers() {
        return users.stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponse getUserById(Integer id) {
        return toResponse(findUser(id));
    }

    public UserResponse updateUser(Integer id, UpdateUserRequest request) {
        user user = findUser(id);
        String email = normalizeEmail(request.getEmail());

        boolean emailUsedByAnotherUser = users.stream()
                .anyMatch(existing -> existing.getEmail().equalsIgnoreCase(email)
                        && !existing.getId().equals(id));

        if (emailUsedByAnotherUser) {
            throw new DuplicateEmailException("That email is already used by another user");
        }

        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(email);
        user.setMobileNumber(request.getMobileNumber());

        return toResponse(user);
    }

    public void deleteUser(Integer id) {
        user user = findUser(id);
        users.remove(user);
    }

    private user findUser(Integer id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse toResponse(user user) {
        // Password is intentionally excluded from all API responses.
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getMobileNumber()
        );
    }
}
