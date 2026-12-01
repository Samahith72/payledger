package com.samahith.payledger.domain;

import java.math.BigDecimal;
import java.time.Instant;

import com.samahith.payledger.enums.TransactionStatus;

import com.samahith.payledger.enums.TransactionType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "transactions")
public class Transaction {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false)
    private TransactionType type;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false)
    private TransactionStatus status;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "from_wallet_id", nullable = false)
    private Wallet fromWallet;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "to_wallet_id", nullable = false)
    private Wallet toWallet;

    @Column (nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column (name = "idempotency_key", unique = true)
    private String idempotencyKey;

    @Column (name = "created_at", nullable = false)
    private Instant createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public Wallet getFromWallet() {
        return fromWallet;
    }

    public void setFromWallet(Wallet fromWallet) {
        this.fromWallet = fromWallet;
    }

    public Wallet getToWallet() {
        return toWallet;
    }

    public void setToWallet(Wallet toWallet) {
        this.toWallet = toWallet;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public void setIdempotencyKey(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    

}
