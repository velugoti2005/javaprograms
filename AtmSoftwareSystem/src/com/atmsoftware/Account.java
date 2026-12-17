package com.atmsoftware;

public class Account {
    private String username;
    private String location;
    private String accountNumber;
    private String pin;
    private double balance;
    public Account(String username, String location,
                   String accountNumber, String pin,
                   double balance) {
        this.username = username;
        this.location = location;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public String getLocation() {
        return location;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
    public boolean verifyPin(String pin)
    {
    	return this.pin.equals(pin);
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("Username: " + username);
        System.out.println("Location: " + location);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

}
