package com.kartik.concurrent.engine.store;

import java.util.HashMap;
import java.util.Map;

public class DataStore {

    private final Map<String, String> data = new HashMap<>();

    // SET operation
    public void set(String key, String value) {
        data.put(key, value);
    }

    // GET operation
    public String get(String key) {
        return data.get(key);
    }

    // DELETE operation
    public void delete(String key) {
        data.remove(key);
    }
}
