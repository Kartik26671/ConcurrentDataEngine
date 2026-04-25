package com.kartik.concurrent;

import com.kartik.concurrent.engine.CommandProcessor;
import com.kartik.concurrent.engine.command.Command;
import com.kartik.concurrent.engine.log.TransactionLog;
import com.kartik.concurrent.engine.parser.CommandParser;
import com.kartik.concurrent.engine.service.TransactionService;
import com.kartik.concurrent.engine.store.AccountStore;
import com.kartik.concurrent.engine.store.TransactionStore;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        boolean stressMode = true; // change to false for CLI
        AccountStore store = new AccountStore();

        TransactionLog log = new TransactionLog();
        TransactionStore txnStore = new TransactionStore();
        TransactionService service = new TransactionService(store, log, txnStore);

        CommandParser parser = new CommandParser(store, service);
        CommandProcessor processor = new CommandProcessor();

        ExecutorService executor = Executors.newFixedThreadPool(10);

        //  RUN STRESS TEST
        if (stressMode) {
            runStressTest(service, store, executor);
        } else {
            runCliMode(parser, processor, executor);
        }

        //  SHUTDOWN PROPERLY
        executor.shutdown();

        try {
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }

        // VERIFY FINAL STATE (VERY IMPORTANT)
        System.out.println("Final Balance A: " + store.getAccount("A").getBalance());
        System.out.println("Final Balance B: " + store.getAccount("B").getBalance());
    }

    private static void runStressTest(TransactionService service, AccountStore store, ExecutorService executor) {

        store.createAccount("A", 10000);
        store.createAccount("B", 10000);

        int totalTransfers = 200;

//        String txnId = "TXN-1" ;

        for (int i = 0; i < totalTransfers; i++) {
            int txnNum = i;
            executor.submit(() -> {
                String txnId = "TXN- " + txnNum;
                service.transfer(txnId, "A", "B", 1);
            });
        }
    }
    private static void runCliMode(CommandParser parser, CommandProcessor processor, ExecutorService executor) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("EXIT")) break;

                if (input.trim().isEmpty()) {
                    System.out.println("Empty command. Try again.");
                    continue;
                }

                Command command = parser.parse(input);

                executor.submit(() -> processor.process(command));

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

}

