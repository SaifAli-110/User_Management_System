package com.actify.User_Management_System.Repository;

import com.actify.User_Management_System.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.Set;

public interface RoleRepository extends JpaRepository<Role, Long> {

//    @Query("select r from Role r where r.role = ?1")
    Optional<Role> findByRole(String role);

//    @Query("select r from Role r where r.role in ?1")
    Set<Role> findAllByRoleIn(Set<String> roles);
}
