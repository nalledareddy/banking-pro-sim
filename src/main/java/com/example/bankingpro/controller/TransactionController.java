package com.example.bankingpro.controller;

import com.example.bankingpro.entity.Transaction;
import com.example.bankingpro.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService txService;

    public TransactionController(TransactionService txService) {
        this.txService = txService;
    }

    @PostMapping("/send")
    public ResponseEntity<?> send(Principal principal, @RequestBody Map<String,String> body) {
        String recipient = body.get("recipient"); String amt = body.get("amount"); String note = body.getOrDefault("note", "");
        try {
            var tx = txService.send(principal.getName(), recipient, new BigDecimal(amt), note);
            return ResponseEntity.ok(Map.of("id", tx.getId(), "amount", tx.getAmount(), "to", tx.getToWallet().getUser().getUsername()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error","server_error"));
        }
    }

    @GetMapping("/history")
    public ResponseEntity<?> history(Principal principal) {
        List<Transaction> list = txService.historyForUser(principal.getName());
        return ResponseEntity.ok(list.stream().map(t -> Map.of("id", t.getId(), "from", t.getFromWallet()==null?null:t.getFromWallet().getUser().getUsername(), "to", t.getToWallet()==null?null:t.getToWallet().getUser().getUsername(), "amount", t.getAmount(), "note", t.getNote(), "time", t.getCreatedAt())).toList());
    }
}
