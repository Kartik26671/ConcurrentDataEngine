package com.kartik.concurrent.engine.command;

import com.kartik.concurrent.engine.store.AccountStore;


public class CreateAccountCommand implements Command {

    private final AccountStore store;
    private final String id;
    private final long balance;

    public CreateAccountCommand(AccountStore store, String id, long balance) {
        this.store = store;
        this.id = id;
        this.balance = balance;
    }

    @Override
    public void execute() {
        store.createAccount(id, balance);
        System.out.println("Account created: " + id);
    }
}