package com.example.bankingpro.service;

import com.example.bankingpro.entity.User;
import com.example.bankingpro.entity.Wallet;
import com.example.bankingpro.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final UserRepoWrapper userRepoWrapper;

    public WalletService(WalletRepository walletRepository, UserRepoWrapper userRepoWrapper) {
        this.walletRepository = walletRepository;
        this.userRepoWrapper = userRepoWrapper;
    }

    public Wallet getForUser(String username) {
        User u = userRepoWrapper.findByUsernameOrThrow(username);
        return walletRepository.findByUser(u).orElseThrow(() -> new IllegalStateException("wallet_not_found"));
    }

    @Transactional
    public void deposit(String username, BigDecimal amount) {
        Wallet w = getForUser(username);
        w.setBalance(w.getBalance().add(amount));
        walletRepository.save(w);
    }

    @Transactional
    public void withdraw(String username, BigDecimal amount) {
        Wallet w = getForUser(username);
        if (w.getBalance().compareTo(amount) < 0) throw new IllegalArgumentException("insufficient_funds");
        w.setBalance(w.getBalance().subtract(amount));
        walletRepository.save(w);
    }
}
