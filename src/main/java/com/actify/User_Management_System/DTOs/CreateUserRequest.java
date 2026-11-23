package com.actify.User_Management_System.DTOs;

import com.actify.User_Management_System.Entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CreateUserRequest(

    @NotBlank(message = "name is required")
    String userName,

    @NotBlank(message = "email is required")
            @Email(message = "Invalid Email Address")
    String userEmail,

    @NotBlank(message = "password is required")
    @Size(min = 8, message = "password must be at least 8 characters long")
    String userPassword,

    @NotEmpty(message = "At least one role is required")
    Set<String> userRoles

) {}
