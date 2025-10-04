package com.example.bankingpro.service;

import com.example.bankingpro.entity.Transaction;
import com.example.bankingpro.entity.Wallet;
import com.example.bankingpro.repository.TransactionRepository;
import com.example.bankingpro.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository txRepo;
    private final WalletRepository walletRepository;
    private final UserRepoWrapper userRepoWrapper;

    public TransactionService(TransactionRepository txRepo, WalletRepository walletRepository, UserRepoWrapper userRepoWrapper) {
        this.txRepo = txRepo;
        this.walletRepository = walletRepository;
        this.userRepoWrapper = userRepoWrapper;
    }

    @Transactional
    public Transaction send(String fromUsername, String toUsername, BigDecimal amount, String note) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("invalid_amount");
        var fromUser = userRepoWrapper.findByUsernameOrThrow(fromUsername);
        var toUser = userRepoWrapper.findByUsernameOrThrow(toUsername);
        Wallet fromW = walletRepository.findByUser(fromUser).orElseThrow(() -> new IllegalStateException("no_wallet"));
        Wallet toW = walletRepository.findByUser(toUser).orElseThrow(() -> new IllegalStateException("no_wallet"));
        if (fromW.getBalance().compareTo(amount) < 0) throw new IllegalArgumentException("insufficient_funds");
        fromW.setBalance(fromW.getBalance().subtract(amount));
        toW.setBalance(toW.getBalance().add(amount));
        walletRepository.save(fromW);
        walletRepository.save(toW);
        Transaction tx = new Transaction(fromW, toW, amount, note);
        return txRepo.save(tx);
    }

    public List<Transaction> historyForUser(String username) {
        var user = userRepoWrapper.findByUsernameOrThrow(username);
        Wallet w = walletRepository.findByUser(user).orElse(null);
        if (w == null) return List.of();
        return txRepo.findTop200ByFromWalletOrToWalletOrderByCreatedAtDesc(w, w);
    }
}
