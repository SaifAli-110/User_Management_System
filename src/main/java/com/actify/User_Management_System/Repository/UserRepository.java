package com.actify.User_Management_System.Repository;

import com.actify.User_Management_System.Entity.User;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUserEmail(String userEmail);

    Boolean existsByUserEmail(String userEmail);

    Boolean existsByUserEmailAndUserIdNot(String userEmail, Long userId);
}
