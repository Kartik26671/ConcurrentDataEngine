package com.kartik.concurrent.engine.parser;

import com.kartik.concurrent.engine.command.*;
import com.kartik.concurrent.engine.store.DataStore;

public class CommandParser {

    private final DataStore store;

    public CommandParser(DataStore store) {
        this.store = store;
    }

    public Command parse(String input) {

        String[] parts = input.split(" ");
        String commandType = parts[0].toUpperCase();

        switch (commandType) {

            case "SET":
                return new SetCommand(store, parts[1], parts[2]);

            case "GET":
                return new GetCommand(store, parts[1]);

            case "DELETE":
                return new DeleteCommand(store, parts[1]);

            default:
                throw new IllegalArgumentException("Invalid command");
        }
    }
}