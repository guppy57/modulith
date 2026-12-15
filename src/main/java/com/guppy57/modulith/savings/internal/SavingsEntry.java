package com.guppy57.modulith.savings.internal;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.time.LocalDate;

@Table("savings_entries")
public class SavingsEntry {
    @Id
    private long id;
    private long accountId;
    private LocalDate entryDate;
    private Instant createdAt;
    private double amount;

    public SavingsEntry(long id, long accountId, LocalDate entryDate, Instant createdAt, double amount) {
        this.id = id;
        this.accountId = accountId;
        this.entryDate = entryDate;
        this.createdAt = createdAt;
        this.amount = amount;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getAccountId() {
        return accountId;
    }

    public void setAccountId(long accountId) {
        this.accountId = accountId;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
