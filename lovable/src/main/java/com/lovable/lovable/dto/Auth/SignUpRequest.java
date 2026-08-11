package com.lovable.lovable.dto.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SignUpRequest(@NotBlank @Email String email,
                            @NotBlank String name,
                            @NotBlank String password) {
}
