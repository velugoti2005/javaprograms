package com.atmsoftware;

public class Admin {

	 private static final String ADMIN_PIN = "1234";
	    private boolean adminLoggedIn = false;

	    // Admin login
	    public boolean login(String enteredPin) {
	        if (ADMIN_PIN.equals(enteredPin)) {
	            adminLoggedIn = true;
	            System.out.println("Admin login successful.");
	            return true;
	        } else {
	            System.out.println("Invalid Admin PIN.");
	            return false;
	        }
	    }

	    // View all accounts
	    public void viewAllAccounts(Account[] accounts, int count) {
	        if (!adminLoggedIn) {
	            System.out.println("Access denied. Admin login required.");
	            return;
	        }

	        if (count == 0) {
	            System.out.println("No accounts found.");
	            return;
	        }

	        System.out.println("\n--- All User Accounts ---");

	        for (int i = 0; i < count; i++) {
	            accounts[i].displayAccountDetails();
	            System.out.println("-------------------------");
	        }
	    }

	    // Delete user account
	    public int deleteAccount(Account[] accounts, int count,
	                             String accountNumber) {
	        if (!adminLoggedIn) {
	            System.out.println("Access denied. Admin login required.");
	            return count;
	        }

	        for (int i = 0; i < count; i++) {
	            if (accounts[i].getAccountNumber().equals(accountNumber)) {

	                // Shift remaining accounts
	                for (int j = i; j < count - 1; j++) {
	                    accounts[j] = accounts[j + 1];
	                }

	                accounts[count - 1] = null;

	                System.out.println("Account deleted successfully.");
	                return count - 1;
	            }
	        }

	        System.out.println("Account not found.");
	        return count;
	    }

	    // Admin logout
	    public void logout() {
	        adminLoggedIn = false;
	        System.out.println("Admin logged out successfully.");
	    }
	}



