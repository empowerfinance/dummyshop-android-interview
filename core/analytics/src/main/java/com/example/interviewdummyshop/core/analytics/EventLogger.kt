package com.example.interviewdummyshop.core.analytics

/**
 * The entry point for analytics. Stamps each [LogEvent] with the session, current screen and
 * time, then delivers it to every destination in [LogEvent.destinations].
 *
 * Inject it into ViewModels and log from action handlers, never from Composables.
 */
interface EventLogger {
    fun log(event: LogEvent)
}

/** What a destination receives: the event plus the context the logger added. */
data class LogRecord(
    val destination: LogDestination,
    val sessionId: String,
    val timestampMs: Long,
    val screen: String?,
    val type: String,
    val name: String,
    val details: String? = null,
    val additionalDetails: String? = null,
    val properties: Map<String, Any> = emptyMap(),
)

/** Delivers records to one destination. The app binds one sink per destination. */
interface EventSink {
    val destination: LogDestination
    fun deliver(record: LogRecord)
}
