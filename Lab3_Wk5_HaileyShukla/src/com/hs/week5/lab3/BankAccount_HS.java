package com.hs.week5.lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BankAccount_HS {

    private final String accountNumber;   // must be final (as required)
    protected BigDecimal balance;         // use BigDecimal for money accuracy

    // Constructor with validation of parameterized inputs
    public BankAccount_HS(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber.trim();
        this.balance = bd(initialBalance);
    }

    // Helper to normalize to 2 decimals
    protected BigDecimal bd(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance.doubleValue();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance = balance.add(bd(amount));
    }

    // Base withdraw: allows as long as non-negative
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        BigDecimal amt = bd(amount);
        if (balance.compareTo(amt) < 0) {
            throw new IllegalStateException("Insufficient funds.");
        }
        balance = balance.subtract(amt);
    }

    @Override
    public String toString() {
        return "Account#" + accountNumber + " | Balance: $" + balance.toPlainString();
    }
}
