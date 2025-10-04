package com.example.bankingpro.service;

import com.example.bankingpro.entity.User;
import com.example.bankingpro.entity.Wallet;
import com.example.bankingpro.repository.UserRepository;
import com.example.bankingpro.repository.WalletRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, WalletRepository walletRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(String username, String rawPassword) {
        if (userRepository.existsByUsername(username)) throw new IllegalArgumentException("username_exists");
        User u = new User(username, passwordEncoder.encode(rawPassword));
        userRepository.save(u);
        Wallet w = new Wallet(u, new BigDecimal("1000.00"));
        walletRepository.save(w);
        return u;
    }
}
