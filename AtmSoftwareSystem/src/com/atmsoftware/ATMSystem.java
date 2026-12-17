
package com.atmsoftware;

import java.util.Scanner;

public class ATMSystem {

    private Account[] accounts;
    private int count;

    private AccountLogin ac;
    private Admin ad;

    private Scanner sc;

    public ATMSystem(Account[] accounts, int count) {

        this.accounts = accounts;
        this.count = count;

        sc = new Scanner(System.in);

        ac = new AccountLogin(accounts, count);
        ad = new Admin();
    }

    public static void main(String[] args) {

        Account[] accounts = new Account[100];

        accounts[0] = new Account(
            "Siva", "Hyd", "123456", "1234", 10000);

        ATMSystem system = new ATMSystem(accounts, 1);

        system.start();
    }

    public void start() {

        int choice;

        do {

            System.out.println(
                "\n===== ATM SOFTWARE SYSTEM =====");

            System.out.println("1. User Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    userLogin();
                    break;

                case 2:
                    adminLogin();
                    break;

                case 3:
                    System.out.println(
                        "Thank you for using ATM Software System.");
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        sc.close();
    }

    // User Login

    public void userLogin() {

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.next();

        System.out.print("Enter PIN: ");
        String pin = sc.next();

        if (ac.authenticateUser(accountNumber, pin)) {

            System.out.println(
                "User Login Successful!");

            userMenu();

        } else {

            System.out.println(
                "Invalid Account Number or PIN.");
        }
    }

    // User Menu

    public void userMenu() {

        int choice;

        do {

            System.out.println(
                "\n===== USER MENU =====");

            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Display Account Details");
            System.out.println("5. Logout");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.printf(
                        "Available Balance: ₹%.2f%n",
                        ac.checkBalance());

                    break;

                case 2:

                    System.out.print(
                        "Enter Deposit Amount: ");

                    double depositAmount = sc.nextDouble();

                    ac.deposit(depositAmount);

                    break;

                case 3:

                    System.out.print(
                        "Enter Withdrawal Amount: ");

                    double withdrawAmount = sc.nextDouble();

                    ac.withdraw(withdrawAmount);

                    break;

                case 4:

                    ac.displayAccountDetails();

                    break;

                case 5:

                    ac.logout();

                    System.out.println(
                        "Returning to Main Menu...");

                    break;

                default:

                    System.out.println(
                        "Invalid choice.");
            }

        } while (choice != 5);
    }

    // Admin Login

    public void adminLogin() {

        System.out.print("Enter Admin PIN: ");

        String pin = sc.next();

        if (ad.login(pin)) {

            adminMenu();

        } else {

            System.out.println(
                "Invalid Admin PIN.");
        }
    }

    // Admin Menu

    public void adminMenu() {

        int choice;

        do {

            System.out.println(
                "\n===== ADMIN MENU =====");

            System.out.println("1. View All Accounts");
            System.out.println("2. Delete Account");
            System.out.println("3. Logout");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    ad.viewAllAccounts(accounts, count);

                    break;

                case 2:

                    System.out.print(
                        "Enter Account Number to Delete: ");

                    String accountNumber = sc.next();

                    count = ad.deleteAccount(
                        accounts, count, accountNumber);

                    ac.setCount(count);

                    break;

                case 3:

                    ad.logout();

                    System.out.println(
                        "Returning to Main Menu...");

                    break;

                default:

                    System.out.println(
                        "Invalid choice.");
            }

        } while (choice != 3);
    }
}
