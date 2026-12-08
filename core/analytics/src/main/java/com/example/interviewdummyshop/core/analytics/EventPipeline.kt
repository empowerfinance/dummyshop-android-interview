package com.example.interviewdummyshop.core.analytics

import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/** Implements [EventLogger]: stamps each event and fans it out to the bound [EventSink]s. */
@Singleton
internal class EventPipeline @Inject constructor(
    private val sinks: Set<@JvmSuppressWildcards EventSink>,
) : EventLogger {

    private val sessionId = UUID.randomUUID().toString()

    @Volatile
    private var currentScreen: String? = null

    override fun log(event: LogEvent) {
        if (event.type == LogEventType.SCREEN) currentScreen = event.name
        val now = System.currentTimeMillis()
        event.destinations.forEach { destination ->
            val record = LogRecord(
                destination = destination,
                sessionId = sessionId,
                timestampMs = now,
                screen = currentScreen,
                type = event.type.wire,
                name = event.name,
                details = event.details,
                additionalDetails = event.additionalDetails,
                properties = event.properties.mapKeys { it.key.wire },
            )
            sinks.filter { it.destination == destination }.forEach { it.deliver(record) }
        }
    }
}
