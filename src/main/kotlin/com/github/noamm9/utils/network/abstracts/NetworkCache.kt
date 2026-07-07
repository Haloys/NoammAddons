package com.github.noamm9.utils.network.abstracts

interface NetworkCache<K, V> {
    fun getEntry(key: K): CachedEntry<V>?

    fun get(key: K): CacheResult<V> {
        val entry = getEntry(key) ?: return CacheResult.NotFound
        return if (entry.value == null) CacheResult.Failed else CacheResult.Success(entry.value)
    }

    fun getOrNull(key: K): V? = (get(key) as? CacheResult.Success)?.data

    fun check(key: K, failMessage: String = "$key not found (cached)"): Result<V>? {
        return when (val cached = get(key)) {
            is CacheResult.Failed -> Result.failure(Exception(failMessage))
            is CacheResult.Success -> Result.success(cached.data)
            CacheResult.NotFound -> null
        }
    }
}