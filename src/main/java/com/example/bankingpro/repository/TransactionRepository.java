package com.example.bankingpro.repository;

import com.example.bankingpro.entity.Transaction;
import com.example.bankingpro.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findTop200ByFromWalletOrToWalletOrderByCreatedAtDesc(Wallet from, Wallet to);
}
