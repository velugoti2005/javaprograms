
package com.atmsoftware;

public class AccountLogin {

    private Account[] accounts;
    private int count;
    private Account currentAccount;

    private TransactionValidator validator;

    public AccountLogin(Account[] accounts, int count) {
        this.accounts = accounts;
        this.count = count;
        this.currentAccount = null;
        this.validator = new TransactionValidator();
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean authenticateUser(
            String accountNumber, String pin) {

        for (int i = 0; i < count; i++) {

            if (accounts[i] != null
                    && accounts[i].getAccountNumber()
                    .equals(accountNumber)
                    && accounts[i].verifyPin(pin)) {

                currentAccount = accounts[i];
                return true;
            }
        }

        return false;
    }

    public boolean isLoggedIn() {
        return currentAccount != null;
    }

    public void withdraw(double amount) {

        if (currentAccount == null) {
            System.out.println("Please login first.");
            return;
        }

        if (validator.validateWithdrawal(
                currentAccount.getBalance(), amount)) {

            currentAccount.withdraw(amount);

            System.out.printf(
                "Remaining Balance: ₹%.2f%n",
                currentAccount.getBalance());
        }
    }

    public void deposit(double amount) {

        if (currentAccount == null) {
            System.out.println("Please login first.");
            return;
        }

        if (validator.validateDeposit(amount)) {

            currentAccount.deposit(amount);

            System.out.printf(
                "Updated Balance: ₹%.2f%n",
                currentAccount.getBalance());
        }
    }

    public double checkBalance() {

        if (currentAccount == null) {
            System.out.println("Please login first.");
            return 0;
        }

        return currentAccount.getBalance();
    }

    public void displayAccountDetails() {

        if (currentAccount == null) {
            System.out.println("Please login first.");
            return;
        }

        currentAccount.displayAccountDetails();
    }

    public void logout() {
        currentAccount = null;
        System.out.println("User logged out successfully.");
    }
}
