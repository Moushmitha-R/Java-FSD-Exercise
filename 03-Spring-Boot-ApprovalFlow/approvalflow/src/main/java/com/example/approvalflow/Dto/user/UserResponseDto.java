package com.example.approvalflow.Dto.user;

import com.example.approvalflow.enums.Role;

/** Safe user view - passwordHash is intentionally NOT included. */
public record UserResponseDto(
        String id,
        String name,
        String email,
        Role role,
        boolean active,
        int activeRequestCount) {
}
