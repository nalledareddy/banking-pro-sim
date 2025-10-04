package com.example.bankingpro.repository;

import com.example.bankingpro.entity.Wallet;
import com.example.bankingpro.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByUser(User user);
}
