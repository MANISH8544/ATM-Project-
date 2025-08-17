package com.atm.ui;

import com.atm.model.Account;
import com.atm.service.Bank;
import java.util.*;

public class ATM {
    private Bank bank;
    private Account currentUser;
    private Scanner scanner;
    private boolean isRunning;
    
    public ATM() {
        bank = new Bank();
        scanner = new Scanner(System.in);
        isRunning = true;
    }
    
    public void start() {
        System.out.println("==========================================");
        System.out.println("        WELCOME TO SECURE ATM             ");
        System.out.println("==========================================");
        
        while (isRunning) {
            if (currentUser == null) {
                showLoginScreen();
            } else {
                showMainMenu();
            }
        }
        
        scanner.close();
    }
    
    private void showLoginScreen() {
        System.out.println("\n--- ATM LOGIN ---");
        System.out.println("Test Accounts:");
        System.out.println("Account: 123456, PIN: 1234 (John Doe - Rs.1000.00)");
        System.out.println("Account: 789012, PIN: 5678 (Jane Smith - Rs.2500.50)");
        System.out.println("Account: 345678, PIN: 9999 (Alice Johnson - Rs.500.75)");
        
        System.out.print("\nEnter Account Number (or 'quit' to exit): ");
        String accountNumber = scanner.nextLine();
        
        if (accountNumber.equalsIgnoreCase("quit")) {
            isRunning = false;
            System.out.println("Thank you for using our ATM service!");
            return;
        }
        
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();
        
        currentUser = bank.authenticateUser(accountNumber, pin);
        
        if (currentUser != null) {
            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, " + currentUser.getAccountHolderName() + "!");
        } else {
            System.out.println("\nInvalid account number or PIN. Please try again.");
        }
    }
    
    private void showMainMenu() {
        System.out.println("\n==========================================");
        System.out.println("              MAIN MENU                  ");
        System.out.println("==========================================");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Transaction History");
        System.out.println("5. Change PIN");
        System.out.println("6. Logout");
        System.out.println("7. Exit ATM");
        System.out.println("==========================================");
        System.out.print("Select an option (1-7): ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1":
                checkBalance();
                break;
            case "2":
                withdrawMoney();
                break;
            case "3":
                depositMoney();
                break;
            case "4":
                showTransactionHistory();
                break;
            case "5":
                changePin();
                break;
            case "6":
                logout();
                break;
            case "7":
                isRunning = false;
                System.out.println("Thank you for using our ATM service!");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private void checkBalance() {
        System.out.println("\n--- BALANCE INQUIRY ---");
        System.out.printf("Account Holder: %s\n", currentUser.getAccountHolderName());
        System.out.printf("Account Number: %s\n", currentUser.getAccountNumber());
        System.out.printf("Current Balance: %.2f\n", currentUser.getBalance());
        
        bank.recordTransaction(currentUser.getAccountNumber(), "BALANCE_CHECK", 0.0, currentUser.getBalance());
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void withdrawMoney() {
        System.out.println("\n--- CASH WITHDRAWAL ---");
        System.out.printf("Available Balance: %.2f\n", currentUser.getBalance());
        System.out.println("Select withdrawal amount:");
        System.out.println("1. 20    2. 40    3. 60    4. 100");
        System.out.println("5. 200   6. 500   7. Other Amount");
        System.out.print("Enter your choice: ");
        
        String choice = scanner.nextLine();
        double amount = 0;
        
        switch (choice) {
            case "1": amount = 20; break;
            case "2": amount = 40; break;
            case "3": amount = 60; break;
            case "4": amount = 100; break;
            case "5": amount = 200; break;
            case "6": amount = 500; break;
            case "7":
                System.out.print("Enter amount: ");
                try {
                    amount = Double.parseDouble(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount format.");
                    return;
                }
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        
        if (currentUser.withdraw(amount)) {
            System.out.printf("\nWithdrawal Successful!\n");
            System.out.printf("Amount Withdrawn: %.2f\n", amount);
            System.out.printf("Remaining Balance: %.2f\n", currentUser.getBalance());
            
            bank.recordTransaction(currentUser.getAccountNumber(), "WITHDRAWAL", amount, currentUser.getBalance());
        } else {
            System.out.println("\n Withdrawal Failed!");
            System.out.println("Insufficient funds or invalid amount.");
        }
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void depositMoney() {
        System.out.println("\n--- CASH DEPOSIT ---");
        System.out.print("Enter deposit amount: ");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            
            if (amount <= 0) {
                System.out.println("Amount must be positive.");
                return;
            }
            
            currentUser.deposit(amount);
            
            System.out.printf("\nDeposit Successful!\n");
            System.out.printf("Amount Deposited: %.2f\n", amount);
            System.out.printf("New Balance: %.2f\n", currentUser.getBalance());
            
            bank.recordTransaction(currentUser.getAccountNumber(), "DEPOSIT", amount, currentUser.getBalance());
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format.");
        }
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void showTransactionHistory() {
        System.out.println("\n--- TRANSACTION HISTORY ---");
        List<String> transactions = bank.getTransactionHistory(currentUser.getAccountNumber(), 10);
        
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("Last 10 transactions:");
            System.out.println("==========================================");
            for (String transaction : transactions) {
                System.out.println(transaction);
            }
        }
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void changePin() {
        System.out.println("\n--- CHANGE PIN ---");
        System.out.print("Enter current PIN: ");
        String currentPin = scanner.nextLine();
        
        if (!currentUser.validatePin(currentPin)) {
            System.out.println("Current PIN is incorrect.");
            return;
        }
        
        System.out.print("Enter new PIN (4 digits): ");
        String newPin = scanner.nextLine();
        
        if (newPin.length() != 4 || !newPin.matches("\\d+")) {
            System.out.println("PIN must be exactly 4 digits.");
            return;
        }
        
        System.out.print("Confirm new PIN: ");
        String confirmPin = scanner.nextLine();
        
        if (!newPin.equals(confirmPin)) {
            System.out.println("PINs do not match.");
            return;
        }
        
        currentUser.changePin(newPin);
        System.out.println("PIN changed successfully!");
        
        bank.recordTransaction(currentUser.getAccountNumber(), "PIN_CHANGE", 0.0, currentUser.getBalance());
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void logout() {
        System.out.println("\nLogged out successfully!");
        System.out.println("Thank you for using our ATM, " + currentUser.getAccountHolderName() + "!");
        currentUser = null;
    }
}