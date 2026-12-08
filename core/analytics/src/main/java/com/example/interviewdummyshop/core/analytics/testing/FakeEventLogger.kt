package com.example.interviewdummyshop.core.analytics.testing

import com.example.interviewdummyshop.core.analytics.LogEvent
import com.example.interviewdummyshop.core.analytics.EventLogger

/** For unit tests: records every event in order. */
class FakeEventLogger : EventLogger {
    val loggedEvents = mutableListOf<LogEvent>()

    override fun log(event: LogEvent) {
        loggedEvents += event
    }
}
