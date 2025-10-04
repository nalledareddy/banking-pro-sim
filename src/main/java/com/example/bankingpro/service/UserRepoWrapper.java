package com.example.bankingpro.service;

import com.example.bankingpro.entity.User;
import com.example.bankingpro.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRepoWrapper {
    private final UserRepository userRepository;
    public UserRepoWrapper(UserRepository userRepository){ this.userRepository = userRepository; }
    public User findByUsernameOrThrow(String username){ return userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("user_not_found")); }
}
