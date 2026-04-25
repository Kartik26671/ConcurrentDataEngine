package com.kartik.concurrent.engine.log;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

public class TransactionLog {

    private final List<Transaction> logs = new CopyOnWriteArrayList<>();

//    public void log(String from, String to, long amount, String status) {
//        String id = UUID.randomUUID().toString();
//        Transaction txn = new Transaction(id, from, to, amount, status);
//        logs.add(txn);
//
////        System.out.println("LOG: " + txn);
//
//        // store only, don't print
//        logs.add(txn);
//    }
    public void log(String txnId, String fromId, String toId, long amount, String status) {
        System.out.println("LOG: " + txnId + " | " + fromId + " -> " + toId + " : " + amount + " | " + status);
    }
}