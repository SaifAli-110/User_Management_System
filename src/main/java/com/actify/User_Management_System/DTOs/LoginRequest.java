package com.actify.User_Management_System.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "email is required")
        @Email(message = "Invalid Email Address")
        String userEmail,

        @NotBlank(message = "password is required")
        String userPassword
) {}
