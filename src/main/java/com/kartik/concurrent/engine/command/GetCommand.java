package com.kartik.concurrent.engine.command;

import com.kartik.concurrent.engine.store.DataStore;

public class GetCommand implements Command {

    private final DataStore store;
    private final String key;

    public GetCommand(DataStore store, String key) {
        this.store = store;
        this.key = key;
    }

    @Override
    public void execute() {
        String value = store.get(key);
        System.out.println("Value: " + value);
    }
}
