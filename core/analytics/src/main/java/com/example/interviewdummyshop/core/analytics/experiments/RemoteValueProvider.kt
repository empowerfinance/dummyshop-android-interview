package com.example.interviewdummyshop.core.analytics.experiments

/**
 * Reads feature gates and experiment values that are configured remotely.
 *
 * Every read records an exposure: the first read of a key in a session logs that the user was
 * exposed to it, which is what experiment results are computed from. So read a value at the point
 * where the user actually sees the thing it controls.
 */
interface RemoteValueProvider {

    /** Suspends until remote values have loaded, then returns the gate's value. */
    suspend fun getBoolean(key: String, defaultValue: Boolean = false): Boolean

    /** Like [getBoolean], for string values such as experiment variants. */
    suspend fun getString(key: String, defaultValue: String = ""): String
}
