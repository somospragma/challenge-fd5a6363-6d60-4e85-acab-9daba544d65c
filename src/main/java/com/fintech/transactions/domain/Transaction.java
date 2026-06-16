package com.fintech.transactions.domain;

public class Transaction {
    private String id;
    private String accountNumber;
    private double amount;
    private String currency;
    private String timestamp;

    public Transaction(String id, String accountNumber, double amount, String currency, String timestamp) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.currency = currency;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getTimestamp() {
        return timestamp;
    }
}