package com.actify.User_Management_System.Config;

import com.actify.User_Management_System.Entity.Role;
import com.actify.User_Management_System.Repository.RoleRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        createRole("ROLE_ADMIN");
        createRole("ROLE_MANAGER");
        createRole("ROLE_USER");
    }

    public void createRole(String roleName) {
        if (roleRepository.findByRole(roleName).isEmpty()) {
            Role role = new Role(roleName);
            roleRepository.save(role);
        }
    }
}
