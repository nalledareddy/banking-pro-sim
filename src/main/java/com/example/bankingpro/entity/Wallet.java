package com.example.bankingpro.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "wallets")
public class Wallet {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    private Instant createdAt = Instant.now();

    public Wallet() {}
    public Wallet(User user, BigDecimal balance){ this.user=user; this.balance=balance; this.createdAt=Instant.now(); }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }
    public User getUser(){ return user; }
    public void setUser(User user){ this.user=user; }
    public BigDecimal getBalance(){ return balance; }
    public void setBalance(BigDecimal balance){ this.balance = balance; }
    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
}
