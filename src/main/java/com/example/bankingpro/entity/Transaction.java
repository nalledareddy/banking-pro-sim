package com.example.bankingpro.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "from_wallet_id")
    private Wallet fromWallet;

    @ManyToOne
    @JoinColumn(name = "to_wallet_id")
    private Wallet toWallet;

    @Column(nullable = false)
    private BigDecimal amount;

    private Instant createdAt = Instant.now();

    private String note;

    public Transaction(){}
    public Transaction(Wallet from, Wallet to, BigDecimal amount, String note){ this.fromWallet=from; this.toWallet=to; this.amount=amount; this.note=note; this.createdAt=Instant.now(); }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public Wallet getFromWallet(){ return fromWallet; }
    public void setFromWallet(Wallet fromWallet){ this.fromWallet = fromWallet; }
    public Wallet getToWallet(){ return toWallet; }
    public void setToWallet(Wallet toWallet){ this.toWallet = toWallet; }
    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount = amount; }
    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
    public String getNote(){ return note; }
    public void setNote(String note){ this.note = note; }
}
