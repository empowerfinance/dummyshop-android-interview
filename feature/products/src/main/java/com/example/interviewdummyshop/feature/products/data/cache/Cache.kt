package com.example.interviewdummyshop.feature.products.data.cache

/**
 * Tiny in-memory cache with an optional expiry.
 */
internal class Cache<T> {
    data class Entry<T>(
        val value: T,
        val expiresAtEpochMs: Long?,
    )

    @Volatile
    private var entry: Entry<T>? = null

    fun getIfFresh(nowEpochMs: Long): T? {
        val current = entry ?: return null
        val expiresAt = current.expiresAtEpochMs
        if (expiresAt != null && nowEpochMs >= expiresAt) return null
        return current.value
    }

    fun put(value: T, expiresAtEpochMs: Long?) {
        entry = Entry(value = value, expiresAtEpochMs = expiresAtEpochMs)
    }

    fun clear() {
        entry = null
    }
}

