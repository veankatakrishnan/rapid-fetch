package com.rapidfetch.core;

/**
 * Phase 2: Object-Oriented Refactoring
 * Represents a single key-value entry in our in-memory data store.
 * Encapsulates the value and metadata like creation and expiration times.
 */
public class CacheEntry {

    // The actual raw data. Marked as private to enforce encapsulation.
    private String value;
    
    // Metadata
    private final long createdAt;
    private long expiresAt; // -1 can represent "never expires"

    public CacheEntry(String value) {
        this.value = value;
        this.createdAt = System.currentTimeMillis();
        this.expiresAt = -1; // -1 means no TTL by default
    }

    public CacheEntry(String value, long timeToLiveMillis) {
        this.value = value;
        this.createdAt = System.currentTimeMillis();
        this.expiresAt = this.createdAt + timeToLiveMillis;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(long expiresAt) {
        this.expiresAt = expiresAt;
    }

    /**
     * Helper method to check if this entry has expired.
     */
    public boolean isExpired() {
        if (expiresAt == -1) {
            return false; // No expiration set
        }
        return System.currentTimeMillis() > expiresAt;
    }
}
