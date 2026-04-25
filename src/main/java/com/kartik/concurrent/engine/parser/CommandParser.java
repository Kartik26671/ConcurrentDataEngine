package com.kartik.concurrent.engine.parser;

import com.kartik.concurrent.engine.command.*;
import com.kartik.concurrent.engine.service.TransactionService;
import com.kartik.concurrent.engine.store.AccountStore;


public class CommandParser {

    private final AccountStore store;
    private final TransactionService transactionService;

    public CommandParser(AccountStore store, TransactionService transactionService) {
        this.store = store;
        this.transactionService = transactionService;
    }

    public Command parse(String input) {

        String[] parts = input.split(" ");
        String commandType = parts[0].toUpperCase();

        switch (commandType) {

            case "CREATE":
                return new CreateAccountCommand(store, parts[1], Long.parseLong(parts[2]));

            case "TRANSFER":
                String txnId = "TXN-" + System.nanoTime();
                return new TransferCommand(transactionService, txnId, parts[1], parts[2], Long.parseLong(parts[3]));
            case "BALANCE":
                return new BalanceCommand(store, parts[1]);

            default:
                throw new IllegalArgumentException("Invalid command");
        }
    }
}