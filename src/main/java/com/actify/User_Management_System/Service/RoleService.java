package com.actify.User_Management_System.Service;

import com.actify.User_Management_System.Entity.Role;
import com.actify.User_Management_System.Exception.ResourceNotFoundException;
import com.actify.User_Management_System.Repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository){
        this.roleRepository = roleRepository;
    }

    public Set<Role> getRoles(Set<String> roleNames) {

        Set<String> normalizedNames = roleNames.stream()
                .map(String::trim)
                .map(String::toUpperCase)
                .map(name -> name.startsWith("ROLE_")
                        ? name : "ROLE_" + name)
                .collect(Collectors.toSet());

        Set<Role> roles =
                roleRepository.findAllByRoleIn(normalizedNames);

        if (roles.size() != normalizedNames.size()) {
            throw new ResourceNotFoundException(
                    "One or more roles do not exist"
            );
        }
        return roles;
    }
}