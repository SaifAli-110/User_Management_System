package com.actify.User_Management_System.Controller;

import com.actify.User_Management_System.DTOs.AuthResponse;
import com.actify.User_Management_System.DTOs.LoginRequest;
import com.actify.User_Management_System.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    private AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest request){

        try{
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);

        }catch(BadCredentialsException exception){

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "error" , "Invalid email or password"
                    ));
        }
    }
}
