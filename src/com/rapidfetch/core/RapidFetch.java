package com.rapidfetch.core;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class RapidFetch {

    private final Map<String, CacheEntry> store;
    private final ScheduledExecutorService cleanupExecutor;

    public RapidFetch() {
        this.store = new ConcurrentHashMap<>();
        this.cleanupExecutor = Executors.newSingleThreadScheduledExecutor();
        this.cleanupExecutor.scheduleAtFixedRate(this::evictExpiredKeys, 100, 100, TimeUnit.MILLISECONDS);
    }

    public void set(String key, String value) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        store.put(key, new CacheEntry(value));
    }

    public void set(String key, String value, long ttlMillis) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        store.put(key, new CacheEntry(value, ttlMillis));
    }

    public String get(String key) {
        if (key == null) return null;
        
        CacheEntry entry = store.get(key);
        if (entry == null) return null;

        if (entry.isExpired()) {
            store.remove(key);
            return null;
        }

        return entry.getValue();
    }

    public void del(String key) {
        if (key != null) {
            store.remove(key);
        }
    }

    public void shutdown() {
        cleanupExecutor.shutdown();
    }

    private void evictExpiredKeys() {
        if (store.isEmpty()) return;

        int sampleSize = 20;
        boolean shouldRunAgain;

        do {
            int expiredCount = 0;
            int keysChecked = 0;

            for (Map.Entry<String, CacheEntry> entry : store.entrySet()) {
                if (keysChecked >= sampleSize) break; 
                keysChecked++;
                if (entry.getValue().isExpired()) {
                    store.remove(entry.getKey());
                    expiredCount++;
                }
            }

            shouldRunAgain = keysChecked > 0 && (double) expiredCount / keysChecked > 0.25;
            
        } while (shouldRunAgain && !store.isEmpty());
    }
}
