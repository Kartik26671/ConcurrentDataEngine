package com.kartik.concurrent;

import com.kartik.concurrent.engine.CommandProcessor;
import com.kartik.concurrent.engine.command.Command;
import com.kartik.concurrent.engine.parser.CommandParser;
import com.kartik.concurrent.engine.store.DataStore;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        DataStore store = new DataStore();
        CommandProcessor processor = new CommandProcessor();
        CommandParser parser = new CommandParser(store);

        ExecutorService executor = Executors.newFixedThreadPool(5);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter commands (SET key value | GET key | DELETE key). Type EXIT to stop.");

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

        executor.shutdown();

        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }

        scanner.close();
    }
}