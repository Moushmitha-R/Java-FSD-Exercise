package com.access.user.DTO;

public record UserResponse(
        String id,
        String firstName,
        String lastName,
        String email,
        String mobileNumber
) {
}

