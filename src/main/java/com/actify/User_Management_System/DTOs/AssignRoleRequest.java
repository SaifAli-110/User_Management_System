package com.actify.User_Management_System.DTOs;

import com.actify.User_Management_System.Entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.Set;

public record AssignRoleRequest(

        @NotEmpty(message = "userRoles is required")
        Set<String> userRoles
) {
}
