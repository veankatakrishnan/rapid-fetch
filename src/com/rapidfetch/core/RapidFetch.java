package com.rapidfetch.core;

import java.util.HashMap;
import java.util.Map;

/**
 * Phase 2: Object-Oriented Refactoring
 * This class represents the core engine of our in-memory data store.
 */
public class RapidFetch {

    /*
     * We have updated our map to store our new CacheEntry object
     * instead of a raw String. This allows us to store metadata!
     */
    private final Map<String, CacheEntry> store;

    public RapidFetch() {
        this.store = new HashMap<>();
    }

    /**
     * Sets a key to hold the string value with no expiration.
     */
    public void set(String key, String value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        store.put(key, new CacheEntry(value));
    }

    /**
     * Sets a key to hold the string value with a specific Time-To-Live (TTL).
     * 
     * @param key        The key to store.
     * @param value      The value to associate with the key.
     * @param ttlMillis  How long (in milliseconds) before the key expires.
     */
    public void set(String key, String value, long ttlMillis) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        store.put(key, new CacheEntry(value, ttlMillis));
    }

    /**
     * Get the value of the specified key.
     * If the key has expired, it is deleted and null is returned.
     */
    public String get(String key) {
        if (key == null) {
            return null;
        }
        
        CacheEntry entry = store.get(key);
        
        if (entry == null) {
            return null; // Key doesn't exist
        }

        // Lazy Eviction: Check if the entry is expired right when someone asks for it
        if (entry.isExpired()) {
            store.remove(key); // Clean it up!
            return null;       // Act as if it never existed
        }

        return entry.getValue();
    }

    /**
     * Removes the specified key.
     */
    public void del(String key) {
        if (key != null) {
            store.remove(key);
        }
    }
}
