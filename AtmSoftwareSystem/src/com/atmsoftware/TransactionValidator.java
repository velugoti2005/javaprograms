
package com.atmsoftware;

public class TransactionValidator {

    public boolean isValidAmount(double amount) {
        return amount > 0 && amount % 100 == 0;
    }

    public boolean hasSufficientBalance(
            double balance, double amount) {

        return balance >= amount;
    }

    public boolean validateWithdrawal(
            double balance, double amount) {

        if (!isValidAmount(amount)) {
            System.out.println(
                "Invalid amount. Enter a positive multiple of 100.");
            return false;
        }

        if (!hasSufficientBalance(balance, amount)) {
            System.out.println("Insufficient balance.");
            return false;
        }

        return true;
    }

    public boolean validateDeposit(double amount) {

        if (!isValidAmount(amount)) {
            System.out.println(
                "Invalid deposit. Enter a positive multiple of 100.");
            return false;
        }

        return true;
    }
}
