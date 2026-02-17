package com.kartik.concurrent;

import com.kartik.concurrent.engine.CommandProcessor;
import com.kartik.concurrent.engine.command.SetCommand;
import com.kartik.concurrent.engine.command.GetCommand;
import com.kartik.concurrent.engine.command.DeleteCommand;
import com.kartik.concurrent.engine.store.DataStore;

public class Main {

    public static void main(String[] args) {

        // Create core components
        DataStore store = new DataStore();
        CommandProcessor processor = new CommandProcessor();

        //  TEST SET
        SetCommand setCommand = new SetCommand(store, "name", "Kartik");
        processor.process(setCommand);

        //  TEST GET
        GetCommand getCommand = new GetCommand(store, "name");
        processor.process(getCommand);

        //  TEST DELETE
        DeleteCommand deleteCommand = new DeleteCommand(store, "name");
        processor.process(deleteCommand);

        //  VERIFY DELETE
        processor.process(getCommand);
    }
}

