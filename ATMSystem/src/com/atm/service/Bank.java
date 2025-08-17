package com.atm.service;

import com.atm.model.Account;
import com.atm.model.Transaction;
import java.util.*;

public class Bank {
    private Map<String, Account> accounts;
    private List<Transaction> transactionHistory;
    private int transactionCounter;
    
    public Bank() {
        accounts = new HashMap<>();
        transactionHistory = new ArrayList<>();
        transactionCounter = 1000;
        initializeAccounts();
    }
    
    private void initializeAccounts() {
        // Pre-populate with some test accounts
        accounts.put("123456", new Account("123456", "1234", 1000.00, "John Doe"));
        accounts.put("789012", new Account("789012", "5678", 2500.50, "Jane Smith"));
        accounts.put("345678", new Account("345678", "9999", 500.75, "Alice Johnson"));
    }
    
    public Account authenticateUser(String accountNumber, String pin) {
        Account account = accounts.get(accountNumber);
        if (account != null && account.validatePin(pin)) {
            return account;
        }
        return null;
    }
    
    public void recordTransaction(String accountNumber, String type, double amount, double balanceAfter) {
        String transactionId = "TXN" + (transactionCounter++);
        Transaction transaction = new Transaction(transactionId, accountNumber, type, amount, balanceAfter);
        transactionHistory.add(transaction);
    }
    
    public List<String> getTransactionHistory(String accountNumber, int limit) {
        List<String> userTransactions = new ArrayList<>();
        int count = 0;
        
        for (int i = transactionHistory.size() - 1; i >= 0 && count < limit; i--) {
            Transaction transaction = transactionHistory.get(i);
            if (transaction.getAccountNumber().equals(accountNumber)) {
                userTransactions.add(transaction.getTransactionDetails());
                count++;
            }
        }
        
        return userTransactions;
    }
    
    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }
    
    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }
}