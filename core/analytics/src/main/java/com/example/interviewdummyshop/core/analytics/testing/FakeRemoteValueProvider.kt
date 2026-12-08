package com.example.interviewdummyshop.core.analytics.testing

import com.example.interviewdummyshop.core.analytics.experiments.RemoteValueProvider

/** For unit tests: serves [values] immediately and records which keys were read. */
class FakeRemoteValueProvider(
    var values: Map<String, String> = emptyMap(),
) : RemoteValueProvider {
    /** Keys read so far, in order. Each read is an exposure. */
    val exposedKeys = mutableListOf<String>()

    override suspend fun getBoolean(key: String, defaultValue: Boolean): Boolean {
        exposedKeys += key
        return values[key]?.toBooleanStrictOrNull() ?: defaultValue
    }

    override suspend fun getString(key: String, defaultValue: String): String {
        exposedKeys += key
        return values[key] ?: defaultValue
    }
}
