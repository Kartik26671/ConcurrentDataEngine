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
        if (value == null) {
            System.out.println(Thread.currentThread().getName() + " GET: " + key + " -> NOT FOUND");
        } else {
            System.out.println(Thread.currentThread().getName() + " GET: " + key + " -> " + value);
        }
    }
}
