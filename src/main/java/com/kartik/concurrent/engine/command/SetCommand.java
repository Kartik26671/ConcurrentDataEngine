package com.kartik.concurrent.engine.command;

import com.kartik.concurrent.engine.store.DataStore;

public class SetCommand implements Command {

    private final DataStore store;
    private final String key;
    private final String value;

    public SetCommand(DataStore store, String key, String value) {
        this.store = store;
        this.key = key;
        this.value = value;
    }

    @Override
    public void execute() {
        store.set(key, value);
    }
}
