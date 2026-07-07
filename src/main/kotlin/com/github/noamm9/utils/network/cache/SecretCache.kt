package com.github.noamm9.utils.network.cache

import com.github.noamm9.utils.network.abstracts.CachedEntry
import com.github.noamm9.utils.network.abstracts.NetworkCache
import com.google.common.cache.CacheBuilder
import java.util.concurrent.*

object SecretCache: NetworkCache<String, Long> {
    private val entries = CacheBuilder.newBuilder().expireAfterAccess(1, TimeUnit.MINUTES).build<String, CachedEntry<Long>>()

    override fun getEntry(key: String): CachedEntry<Long>? = entries.getIfPresent(key.lowercase())

    fun addToCache(key: String, value: Long) = entries.put(key.lowercase(), CachedEntry(value))
    fun addFailedToCache(key: String) = entries.put(key.lowercase(), CachedEntry(null))
}