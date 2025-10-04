package com.example.bankingpro.controller;

import com.example.bankingpro.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @GetMapping("/balance")
    public ResponseEntity<?> balance(Principal principal) {
        try {
            var w = walletService.getForUser(principal.getName());
            return ResponseEntity.ok(Map.of("account", w.getUser().getUsername(), "balance", w.getBalance()));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(Principal principal, @RequestBody Map<String, String> body) {
        try {
            BigDecimal amount = new BigDecimal(body.get("amount"));
            walletService.deposit(principal.getName(), amount);
            return ResponseEntity.ok(Map.of("status","ok"));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(Principal principal, @RequestBody Map<String, String> body) {
        try {
            BigDecimal amount = new BigDecimal(body.get("amount"));
            walletService.withdraw(principal.getName(), amount);
            return ResponseEntity.ok(Map.of("status","ok"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error","server_error"));
        }
    }
}
