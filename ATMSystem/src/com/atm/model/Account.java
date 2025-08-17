package com.atm.model;

public class Account {
    private String accountNumber;
    private String pin;
    private double balance;
    private String accountHolderName;
    
    public Account(String accountNumber, String pin, double initialBalance, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = initialBalance;
        this.accountHolderName = accountHolderName;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public void changePin(String newPin) {
        this.pin = newPin;
    }
}