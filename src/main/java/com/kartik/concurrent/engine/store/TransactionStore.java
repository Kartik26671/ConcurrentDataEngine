package com.kartik.concurrent.engine.store;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class TransactionStore {

    private final Set<String> processed = ConcurrentHashMap.newKeySet();

    // ATOMIC CHECK + INSERT
    public boolean markIfNotProcessed(String txnId) {
        return processed.add(txnId);
    }
}