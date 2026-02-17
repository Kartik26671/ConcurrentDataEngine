package com.kartik.concurrent.engine.command;

import com.kartik.concurrent.engine.store.DataStore;

public class DeleteCommand implements Command {

    private final DataStore store;
    private final String key;

    public DeleteCommand(DataStore store, String key) {
        this.store = store;
        this.key = key;
    }

    @Override
    public void execute() {
        store.delete(key);
        System.out.println("Deleted key: " + key);
    }
}
