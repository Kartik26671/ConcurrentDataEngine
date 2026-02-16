package com.kartik;

import com.kartik.engine.store.DataStore;

public class Main {

    public static void main(String[] args) {

        DataStore store = new DataStore();

        store.set("name", "Kartik");

        System.out.println(store.get("name"));
    }
}
