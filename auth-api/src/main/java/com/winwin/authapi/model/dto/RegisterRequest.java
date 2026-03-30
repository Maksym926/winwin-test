package com.winwin.authapi.model.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest(
        @NotBlank(message = "email is required")
        String email,

        @NotBlank(message = "password is required")
        String password
) {
}
