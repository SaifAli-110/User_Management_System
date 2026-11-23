package com.actify.User_Management_System.DTOs;

import com.actify.User_Management_System.Entity.Role;

import java.util.Set;

public record UserResponse(
        Long userId,
        String userName,
        String userEmail,
        Set<String> userRoles
) {}
