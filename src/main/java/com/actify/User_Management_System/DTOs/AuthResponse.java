package com.actify.User_Management_System.DTOs;

public record AuthResponse(
        String tokenType,
        String accessToken
) {}