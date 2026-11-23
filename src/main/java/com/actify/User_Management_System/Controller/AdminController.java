package com.actify.User_Management_System.Controller;

import com.actify.User_Management_System.DTOs.AssignRoleRequest;
import com.actify.User_Management_System.DTOs.CreateUserRequest;
import com.actify.User_Management_System.DTOs.UpdateUserRequest;
import com.actify.User_Management_System.DTOs.UserResponse;
import com.actify.User_Management_System.Service.UserService;
import jakarta.validation.Valid;
import org.apache.catalina.LifecycleState;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/user")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService){
        this.userService = userService;
    }

//    create user
    @PostMapping
    public ResponseEntity<UserResponse> createUserDetails(
            @Valid @RequestBody CreateUserRequest request
            ){

        UserResponse userResponse = userService.createUser(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userResponse);
    }

//    Get All users
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUserDetails(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

//    Get user by id
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long userId){
        return ResponseEntity.ok(userService.getUserById(userId));
    }

//    Update a user detail
    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> updateUserDetails(@PathVariable Long userId,
                                                          @Valid @RequestBody UpdateUserRequest request){
        UserResponse userResponse = userService.updateUser(userId, request);
        return ResponseEntity.ok(userResponse);
    }

//    delete user detail
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUserDetails(@PathVariable Long userId){
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

//    Assign user to role
    @PutMapping("/{roleId}/roles")
    public ResponseEntity<UserResponse>
    assignUserToRole(@PathVariable Long roleId,
                     @Valid @RequestBody AssignRoleRequest request){
        return ResponseEntity.ok(userService.assignUserToRole(roleId, request));
    }
}
