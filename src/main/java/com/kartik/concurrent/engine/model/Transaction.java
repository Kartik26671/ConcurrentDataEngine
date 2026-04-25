package com.kartik.concurrent.engine.model;

public class Transaction {

    private final String txnId;
    private final String from;
    private final String to;
    private final long amount;

    public Transaction(String txnId, String from, String to, long amount) {
        this.txnId = txnId;
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    public String getTxnId() {
        return txnId;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public long getAmount() {
        return amount;
    }
}