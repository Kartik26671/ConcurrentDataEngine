package com.kartik.concurrent.engine.store;

import java.util.concurrent.ConcurrentHashMap;

public class DataStore {

    private final ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();

    public void set(String key, String value) {
        map.put(key, value);
        System.out.println(Thread.currentThread().getName() + " SET: " + key + " -> " + value);
    }

    public String get(String key) {
        String value = map.get(key);
        System.out.println(Thread.currentThread().getName() + " GET: " + key + " -> " + value);
        return value;
    }

    public void delete(String key) {
        map.remove(key);
        System.out.println(Thread.currentThread().getName() + " DELETE: " + key);
    }
}