package com.access.user.DTO;

public record UserResponse(
        Integer id,
        String firstName,
        String lastName,
        String email,
        String mobileNumber
) {
}

