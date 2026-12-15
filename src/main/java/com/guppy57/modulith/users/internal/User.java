package com.guppy57.modulith.users.internal;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table("users")
public class User {
    @Id
    private UUID id;
    private String email;
    private Instant createdAt;
    private String sortDirection;
    private int weekStartDay;
    private double savingsGoal;
    private double savingsMonthlyGoal;

    public User(UUID id, String email, Instant createdAt, String sortDirection, int weekStartDay, double savingsGoal, double savingsMonthlyGoal) {
        this.id = id;
        this.email = email;
        this.createdAt = createdAt;
        this.sortDirection = sortDirection;
        this.weekStartDay = weekStartDay;
        this.savingsGoal = savingsGoal;
        this.savingsMonthlyGoal = savingsMonthlyGoal;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getSortDirection() {
        return sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }

    public int getWeekStartDay() {
        return weekStartDay;
    }

    public void setWeekStartDay(int weekStartDay) {
        this.weekStartDay = weekStartDay;
    }

    public double getSavingsGoal() {
        return savingsGoal;
    }

    public void setSavingsGoal(double savingsGoal) {
        this.savingsGoal = savingsGoal;
    }

    public double getSavingsMonthlyGoal() {
        return savingsMonthlyGoal;
    }

    public void setSavingsMonthlyGoal(double savingsMonthlyGoal) {
        this.savingsMonthlyGoal = savingsMonthlyGoal;
    }
}
