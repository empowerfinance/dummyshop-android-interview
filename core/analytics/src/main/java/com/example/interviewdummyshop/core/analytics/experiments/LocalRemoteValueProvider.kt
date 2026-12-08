package com.example.interviewdummyshop.core.analytics.experiments

import com.example.interviewdummyshop.core.analytics.EventLogger
import com.example.interviewdummyshop.core.analytics.LogEvent
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Stands in for a remote config SDK. Values come from [RemoteValues], which the app provides.
 * Like a real SDK it takes a moment to load.
 */
@Singleton
internal class LocalRemoteValueProvider @Inject constructor(
    private val remoteValues: RemoteValues,
    private val eventLogger: EventLogger,
) : RemoteValueProvider {

    private val createdAtMs = System.currentTimeMillis()
    private val exposedThisSession = mutableSetOf<String>()

    override suspend fun getBoolean(key: String, defaultValue: Boolean): Boolean {
        awaitReady()
        logExposure(key)
        return remoteValues.values[key]?.toBooleanStrictOrNull() ?: defaultValue
    }

    override suspend fun getString(key: String, defaultValue: String): String {
        awaitReady()
        logExposure(key)
        return remoteValues.values[key] ?: defaultValue
    }

    /** Logs the exposure once per key per session. Keys with no configured value are not logged. */
    private fun logExposure(key: String) {
        val value = remoteValues.values[key] ?: return
        val firstExposure = synchronized(exposedThisSession) { exposedThisSession.add(key) }
        if (firstExposure) eventLogger.log(LogEvent.experiment(name = key, variant = value))
    }

    private suspend fun awaitReady() {
        val remaining = INIT_DELAY_MS - (System.currentTimeMillis() - createdAtMs)
        if (remaining > 0) delay(remaining)
    }

    private companion object {
        const val INIT_DELAY_MS = 500L
    }
}

/** The values the app is configured with: gate keys to "true"/"false", experiment keys to a variant name. */
class RemoteValues(val values: Map<String, String>)
