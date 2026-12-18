package org.soroth.procuctapi.features.user.dto;

public record UserResponse(
        Long id,
        String email,
        String profileUrl,
        String bio
) {
}
