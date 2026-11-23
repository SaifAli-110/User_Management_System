package com.actify.User_Management_System.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequest(

        @NotBlank(message = "name is required")
        String userName,

        @NotBlank(message = "email is required")
        @Email(message = "Invalid Email Address")
        String userEmail
) {}
