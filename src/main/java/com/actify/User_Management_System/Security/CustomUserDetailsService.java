package com.actify.User_Management_System.Security;

import com.actify.User_Management_System.Entity.User;
import com.actify.User_Management_System.Repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userEmail)
            throws UsernameNotFoundException {

        User user =  userRepository.findByUserEmail(userEmail
                .trim().toLowerCase())
                .orElseThrow(() ->
                    new UsernameNotFoundException(
                            "user not found exception: "+userEmail
                    )
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUserEmail())
                .password(user.getUserPassword())
                .authorities(
                        user.getRoles()
                                .stream()
                                .map(role -> role.getRole())
                                .toArray(String[]::new)
                )
                .build();
    }
}
