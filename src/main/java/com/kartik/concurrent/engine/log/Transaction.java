package com.kartik.concurrent.engine.log;

public class Transaction {

    private final String id;
    private final String from;
    private final String to;
    private final long amount;
    private final String status;
    private final long timestamp;

    public Transaction(String id, String from, String to, long amount, String status) {
        this.id = id;
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.status = status;
        this.timestamp = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "TXN[" + id + "] " + from + " → " + to +
                " : " + amount + " | " + status;
    }
}