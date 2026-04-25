package com.kartik.concurrent.engine.service;

import com.kartik.concurrent.engine.log.TransactionLog;
import com.kartik.concurrent.engine.model.Account;
import com.kartik.concurrent.engine.store.AccountStore;
import com.kartik.concurrent.engine.store.AccountStore;
import com.kartik.concurrent.engine.store.TransactionStore;

public class TransactionService {

    private final AccountStore store;
    private final TransactionLog log;
    private final TransactionStore txnStore;

    public TransactionService(AccountStore store, TransactionLog log, TransactionStore txnStore) {
        this.store = store;
        this.log = log;
        this.txnStore = txnStore;
    }

    public void transfer(String txnId, String fromId, String toId, long amount) {
        if (!txnStore.markIfNotProcessed(txnId)) {
            log.log(txnId, fromId, toId, amount, "SKIPPED: DUPLICATE");
            return;
        }

        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Cannot transfer to same account");
        }

        Account from = store.getAccount(fromId);
        Account to = store.getAccount(toId);

        if (from == null || to == null) {
            throw new IllegalArgumentException("Account not found");
        }

        //  LOCK ORDERING (deadlock prevention)
        Account first = fromId.compareTo(toId) < 0 ? from : to;
        Account second = fromId.compareTo(toId) < 0 ? to : from;

        first.getLock().lock();
        second.getLock().lock();

//        try {
//
//            if (from.getBalance() < amount) {
//                log.log(fromId, toId, amount, "FAILED: INSUFFICIENT");
//                return;
//            }
//
//            from.withdraw(amount);
//            to.deposit(amount);
//
//            log.log(fromId, toId, amount, "SUCCESS");
//
//        } catch (Exception e) {
//
//            log.log(fromId, toId, amount, "FAILED: ERROR");
//            throw e;
//
//        } finally {
//            second.getLock().unlock();
//            first.getLock().unlock();
//
//        }


//        first.getLock().lock();
//        second.getLock().lock();

        try {

            if (!from.withdraw(amount)) {
                log.log(txnId, fromId, toId, amount, "FAILED: INSUFFICIENT");
                return;
            }

            to.deposit(amount);

            log.log(txnId, fromId, toId, amount, "SUCCESS");

        } finally {
            second.getLock().unlock();
            first.getLock().unlock();
        }
//        txnStore.markProcessed(txnId);

    }
}