package com.hs.week5.lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount_HS extends BankAccount_HS {

    private static final BigDecimal MIN_BAL = BigDecimal.valueOf(50.00)
            .setScale(2, RoundingMode.HALF_UP);

    public SavingsAccount_HS(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    // Override withdraw to enforce $50 minimum remaining balance
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        BigDecimal amt = BigDecimal.valueOf(amount).setScale(2, RoundingMode.HALF_UP);
        BigDecimal projected = balance.subtract(amt);
        if (projected.compareTo(MIN_BAL) < 0) {
            throw new IllegalStateException(
                "Withdrawal denied: Savings must keep at least $50.00 after withdrawal.");
        }
        balance = projected;
    }
}
