package com.anantixia.ixia.jwt.model;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Enter valid email")
    @NotBlank(message = "Email is required")
    private String email;

    @Size(min = 6, message = "Password min 6 characters")
    @NotBlank(message = "Password is required")
    private String password;
}