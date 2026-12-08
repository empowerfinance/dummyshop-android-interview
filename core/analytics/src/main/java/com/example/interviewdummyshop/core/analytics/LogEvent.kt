package com.example.interviewdummyshop.core.analytics

/**
 * One analytics event. Build it with the companion builders, not the constructor.
 *
 * Each event records something the app or the user actually did, at the moment it happened.
 * The current screen, session id and time are added by the logger, so callers never pass them.
 */
data class LogEvent(
    val type: LogEventType,
    val name: String,
    val details: String? = null,
    val additionalDetails: String? = null,
    val properties: Map<AnalyticsProperty, Any> = emptyMap(),
    val destinations: Set<LogDestination> = JOURNEY_DESTINATIONS,
) {
    companion object {
        private val JOURNEY_DESTINATIONS = setOf(
            LogDestination.TECHNICAL_HEALTH,
            LogDestination.PRODUCT_ANALYTICS,
            LogDestination.SESSION_REPLAY,
        )
        private val EXPOSURE_DESTINATIONS = setOf(
            LogDestination.TECHNICAL_HEALTH,
            LogDestination.PRODUCT_ANALYTICS,
        )

        /** A full screen became visible. Also becomes the screen stamped on every later event. */
        fun screen(name: String, properties: Map<AnalyticsProperty, Any> = emptyMap()): LogEvent =
            LogEvent(LogEventType.SCREEN, name, properties = properties)

        /** The user tapped a button or link. [label] is the visible label, for example "Refresh". */
        fun buttonTap(
            label: String,
            additionalDetails: String? = null,
            properties: Map<AnalyticsProperty, Any> = emptyMap(),
        ): LogEvent = LogEvent(
            type = LogEventType.ACTION,
            name = label,
            details = ActionType.BUTTON_TAP.wire,
            additionalDetails = additionalDetails,
            properties = properties,
        )

        /** The user picked an option, such as a row, chip or toggle. */
        fun userSelection(
            label: String,
            option: String? = null,
            properties: Map<AnalyticsProperty, Any> = emptyMap(),
        ): LogEvent = LogEvent(
            type = LogEventType.ACTION,
            name = label,
            details = ActionType.USER_SELECTION.wire,
            additionalDetails = option,
            properties = properties,
        )

        /** One item of a list or carousel became visible. Log once per appearance, not per recomposition. */
        fun impression(
            name: String,
            subcomponent: String? = null,
            properties: Map<AnalyticsProperty, Any> = emptyMap(),
        ): LogEvent = LogEvent(LogEventType.IMPRESSION, name, details = subcomponent, properties = properties)

        /**
         * A user was exposed to a gate or experiment variant. Logged by [RemoteValueProvider] when a
         * value is read. Features don't call this directly.
         */
        fun experiment(name: String, variant: String): LogEvent =
            LogEvent(LogEventType.EXPERIMENT, name, details = variant, destinations = EXPOSURE_DESTINATIONS)
    }
}

enum class LogEventType(val wire: String) {
    SCREEN("screen"),
    ACTION("action"),
    IMPRESSION("impression"),
    EXPERIMENT("experiment"),
}

enum class ActionType(val wire: String) {
    BUTTON_TAP("button tap"),
    USER_SELECTION("user selection"),
}

/** Property keys. Reuse an existing key before adding one; the names are shared with iOS. */
enum class AnalyticsProperty(val wire: String) {
    ID("id"),
    SOURCE("source"),
    PLACEMENT("placement"),
    COUNT("count"),
    OPTION("option"),
    VARIANT("variant"),
}

/** Where an event is delivered, named by purpose. The app decides which tool backs each one. */
enum class LogDestination {
    /** Structured logs for debugging and triage, such as an error-monitoring tool. */
    TECHNICAL_HEALTH,

    /** The product analytics funnel that dashboards and experiment results are built from. */
    PRODUCT_ANALYTICS,

    /** Session replay. */
    SESSION_REPLAY,
}
