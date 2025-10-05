package com.hs.week5.lab3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DriverMainClass_HS {

    private static double readPositive(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = sc.nextDouble();
                if (v > 0) return v;
                System.out.println("  -> Please enter a positive number.");
            } catch (InputMismatchException ex) {
                System.out.println("  -> Invalid number. Try again.");
                sc.next(); // clear token
            }
        }
    }

    private static String readNonEmpty(Scanner sc, String prompt) {
        System.out.print(prompt);
        String s = sc.next();
        while (s == null || s.isBlank()) {
            System.out.print("  -> Please enter a non-empty value: ");
            s = sc.next();
        }
        return s.trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Lab3 - Week5 (COMP228) ===");
        System.out.println("We will create 3 accounts based on your input.");
        System.out.println();

        // -------- Create 3 Objects with dynamic inputs (Scanner) ----------
        // Object 1: Bank Account for Deposit scenario
        String acc1Num = readNonEmpty(sc, "Enter Account# for BankAccount (Run 1): ");
        double acc1Init = readPositive(sc, "Enter initial balance for BankAccount (Run 1): ");
        BankAccount_HS acc1 = new BankAccount_HS(acc1Num, acc1Init);

        // Object 2: Bank Account for $600 withdrawal scenario
        String acc2Num = readNonEmpty(sc, "Enter Account# for BankAccount (Run 2): ");
        double acc2Init = readPositive(sc, "Enter initial balance for BankAccount (Run 2): ");
        BankAccount_HS acc2 = new BankAccount_HS(acc2Num, acc2Init);

        // Object 3: Savings Account for $2500 withdrawal with $50 min rule
        String acc3Num = readNonEmpty(sc, "Enter Account# for SavingsAccount (Run 3): ");
        double acc3Init = readPositive(sc, "Enter initial balance for SavingsAccount (Run 3): ");
        SavingsAccount_HS acc3 = new SavingsAccount_HS(acc3Num, acc3Init);

        System.out.println("\n--- Run 1 ---");
        System.out.println("Create a Bank Account with initial balance of $" + String.format("%.2f", acc1.getBalance()));
        double depositAmt = 1000.00; // as per lab instruction
        System.out.println("Deposit $" + String.format("%.2f", depositAmt) + " into account...");
        acc1.deposit(depositAmt);
        System.out.println("New balance after depositing $ " + String.format("%.2f", acc1.getBalance()));

        System.out.println("\n--- Run 2 ---");
        double withdrawAmt2 = 600.00; // as per lab instruction
        System.out.println("Withdraw $" + String.format("%.2f", withdrawAmt2) + " from account...");
        try {
            acc2.withdraw(withdrawAmt2);
            System.out.println("New balance after withdrawing $ " + String.format("%.2f", acc2.getBalance()));
        } catch (Exception ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
            System.out.println("Balance remains: $" + String.format("%.2f", acc2.getBalance()));
        }

        System.out.println("\n--- Run 3 (SavingsAccount: enforce $50 minimum) ---");
        double withdrawAmt3 = 2500.00; // as per lab instruction
        System.out.println("Attempt to withdraw $" + String.format("%.2f", withdrawAmt3) + " from SavingsAccount...");
        try {
            acc3.withdraw(withdrawAmt3);
            System.out.println("New balance after withdrawing $ " + String.format("%.2f", acc3.getBalance()));
        } catch (Exception ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
            System.out.println("Balance remains: $" + String.format("%.2f", acc3.getBalance()));
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Run 1 -> " + acc1);
        System.out.println("Run 2 -> " + acc2);
        System.out.println("Run 3 -> " + acc3);

        sc.close();
    }
}
