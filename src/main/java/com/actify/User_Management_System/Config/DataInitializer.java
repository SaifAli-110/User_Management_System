package com.actify.User_Management_System.Config;

import com.actify.User_Management_System.Entity.Role;
import com.actify.User_Management_System.Repository.RoleRepository;
import com.actify.User_Management_System.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.bootstrap-admin.name:}")
    private String adminName;

    @Value("${app.bootstrap-admin.email:}")
    private String adminEmail;

    @Value("${app.bootstrap-admin.password:}")
    private String adminPassword;

    public DataInitializer(
            RoleRepository roleRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public void run(String... args) throws Exception {

        createRole("ROLE_ADMIN");
        createRole("ROLE_MANAGER");
        createRole("ROLE_USER");

        createAdmin();
        System.out.println("Data Initialized Successfully..!");
    }
    public void createRole(String roleName) {
        if (roleRepository.findByRole(roleName).isEmpty()) {
            roleRepository.save(new Role(roleName));
        }
    }
    private void createAdmin() {

        if (adminEmail.isBlank() && adminPassword.isBlank()) {
            System.out.println("Bootstrap Admin Skipped..!");
            return;
        }

        if (userRepository.existsByUserEmail(adminEmail.trim().toLowerCase())) {
            System.out.println("Bootstrap Admin already Exists..!");
        }
    }
}
