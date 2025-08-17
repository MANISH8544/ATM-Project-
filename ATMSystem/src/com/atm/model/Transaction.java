package com.atm.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String transactionId;
    private String accountNumber;
    private String transactionType;
    private double amount;
    private double balanceAfter;
    private String timestamp;
    
    public Transaction(String transactionId, String accountNumber, String transactionType, 
                      double amount, double balanceAfter) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getTransactionType() {
        return transactionType;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public double getBalanceAfter() {
        return balanceAfter;
    }
    
    public String getTimestamp() {
        return timestamp;
    }
    
    public String getTransactionDetails() {
        return String.format("ID: %s | Type: %s | Amount: %.2f | Balance: %.2f | Time: %s",
                transactionId, transactionType, amount, balanceAfter, timestamp);
    }
}