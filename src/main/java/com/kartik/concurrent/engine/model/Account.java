package com.kartik.concurrent.engine.model;

import java.util.concurrent.locks.ReentrantLock;

public class Account {

    private final String id;
    private long balance;
    private final ReentrantLock lock = new ReentrantLock();

    public Account(String id, long balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public long getBalance() {
        return balance;
    }

    public void deposit(long amount) {
        balance += amount;
    }

    public boolean withdraw(long amount) {
        if (balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public ReentrantLock getLock() {
        return lock;
    }
}