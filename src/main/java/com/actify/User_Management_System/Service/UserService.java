package com.actify.User_Management_System.Service;

import com.actify.User_Management_System.DTOs.AssignRoleRequest;
import com.actify.User_Management_System.DTOs.CreateUserRequest;
import com.actify.User_Management_System.DTOs.UpdateUserRequest;
import com.actify.User_Management_System.DTOs.UserResponse;
import com.actify.User_Management_System.Entity.Role;
import com.actify.User_Management_System.Entity.User;
import com.actify.User_Management_System.Exception.DuplicateResourceException;
import com.actify.User_Management_System.Exception.ResourceNotFoundException;
import com.actify.User_Management_System.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleService roleService,
                       PasswordEncoder passwordEncoder
                       ) {
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    //    create a user
    public UserResponse createUser(CreateUserRequest request) {
        String email = normalizeEmail(request.userEmail());

        if (userRepository.existsByUserEmail(email)) {
            throw new DuplicateResourceException("Email already exists");
        }

        User user = new User();
        user.setUserName(request.userName().trim());
        user.setUserEmail(email);


        user.setUserPassword(passwordEncoder.encode(request.userPassword()));


        Set<Role> roles = roleService.getRoles(request.userRoles());

        user.setRoles(roles);

        User savedUser = userRepository.save(user);
        return convertToUserResponse(savedUser);
    }



    //    get all user details
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::convertToUserResponse)
                .toList();
    }

    //    get all user details by userId.
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {
        return userRepository.findById(userId)
                .map(this::convertToUserResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }


    //  Update user details
    public UserResponse updateUser(
            Long id,
            UpdateUserRequest request) {

        User user = findUser(id);
        String email = normalizeEmail(request.userEmail());

        if (userRepository.existsByUserEmailAndUserIdNot(email, id)) {
            throw new DuplicateResourceException(
                    "Email already belongs to another user"
            );
        }

        user.setUserName(request.userName().trim());
        user.setUserEmail(email);

        User updatedUser = userRepository.save(user);
        return convertToUserResponse(updatedUser);
    }

//    Delete User
    public void deleteUser(Long id){
        User user = findUser(id);
        userRepository.delete(user);
    }

//    user assign role
    public UserResponse assignUserToRole(Long roleId,
                                         AssignRoleRequest request){
        User user = findUser(roleId);
        Set<Role> roles  = roleService.getRoles(request.userRoles());

        user.setRoles(roles);
        User updateUser = userRepository.save(user);
        return convertToUserResponse(updateUser);

     }


//find user
    private User findUser(Long id){
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));
    }


    private UserResponse convertToUserResponse(User user) {

        Set<String> roles = user.getRoles()
                .stream()
                .map(Role::getRole)
                .collect(Collectors.toSet());

        return new UserResponse(
                user.getUserId(),
                user.getUserName(),
                user.getUserEmail(),
                roles
        );
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

}
