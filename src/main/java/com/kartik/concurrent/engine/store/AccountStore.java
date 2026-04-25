package com.kartik.concurrent.engine.store;

import com.kartik.concurrent.engine.model.Account;

import java.util.concurrent.ConcurrentHashMap;

public class AccountStore {

    private final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();

    public void createAccount(String id, long balance) {
        accounts.put(id, new Account(id, balance));
    }

    public Account getAccount(String id) {
        return accounts.get(id);
    }
}