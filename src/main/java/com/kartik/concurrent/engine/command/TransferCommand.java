package com.kartik.concurrent.engine.command;

import com.kartik.concurrent.engine.service.TransactionService;

public class TransferCommand implements Command {

    private final TransactionService service;
    private final String from;
    private final String to;
    private final long amount;
    private final String txnId;

    public TransferCommand(TransactionService service, String txnId, String from, String to, long amount) {
        this.service = service;
        this.txnId = txnId;
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    @Override
    public void execute() {
        service.transfer(txnId, from, to, amount);
    }
}