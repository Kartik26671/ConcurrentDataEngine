package com.kartik.concurrent.engine.command;

import com.kartik.concurrent.engine.store.AccountStore;
import com.kartik.concurrent.engine.model.Account;

public class BalanceCommand implements Command {

    private final AccountStore store;
    private final String id;

    public BalanceCommand(AccountStore store, String id) {
        this.store = store;
        this.id = id;
    }

    @Override
    public void execute() {
        Account acc = store.getAccount(id);
        if (acc == null) {
            System.out.println("Account not found");
            return;
        }
        System.out.println("Balance of " + id + " = " + acc.getBalance());
    }
}