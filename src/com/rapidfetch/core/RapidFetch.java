package com.rapidfetch.core;

import java.util.HashMap;
import java.util.Map;

/**
 * Phase 1: Basic Key-Value Store
 * This class represents the core engine of our in-memory data store.
 */
public class RapidFetch {

    /*
     * We declare 'store' using the Map interface, but instantiate it with a HashMap.
     * We also mark it 'final' so the reference cannot be reassigned.
     */
    private final Map<String, String> store;

    public RapidFetch() {
        this.store = new HashMap<>();
    }

    /**
     * Sets a key to hold the string value.
     * 
     * @param key   The key to store.
     * @param value The value to associate with the key.
     */
    public void set(String key, String value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        store.put(key, value);
    }

    /**
     * Get the value of the specified key.
     * 
     * @param key The key to retrieve.
     * @return The value associated with the key, or null if the key does not exist.
     */
    public String get(String key) {
        if (key == null) {
            return null;
        }
        return store.get(key);
    }

    /**
     * Removes the specified key.
     * 
     * @param key The key to remove.
     */
    public void del(String key) {
        if (key != null) {
            store.remove(key);
        }
    }
}
