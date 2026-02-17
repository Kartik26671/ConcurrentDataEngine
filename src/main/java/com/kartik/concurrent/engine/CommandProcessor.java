package com.kartik.concurrent.engine;

import com.kartik.concurrent.engine.command.Command;

public class CommandProcessor {

    public void process(Command command) {
        command.execute();
    }
}
