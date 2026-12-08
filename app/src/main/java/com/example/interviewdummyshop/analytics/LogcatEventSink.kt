package com.example.interviewdummyshop.analytics

import com.example.interviewdummyshop.core.analytics.EventSink
import com.example.interviewdummyshop.core.analytics.LogDestination
import com.example.interviewdummyshop.core.analytics.LogRecord
import timber.log.Timber

/**
 * Stands in for an analytics vendor. Prints each record to Logcat under the tag
 * `DummyShopEvents`, one line per destination it reaches.
 */
class LogcatEventSink(override val destination: LogDestination) : EventSink {
    override fun deliver(record: LogRecord) {
        Timber.tag(TAG).i(
            "%s | type=%s name=%s details=%s additionalDetails=%s screen=%s properties=%s",
            destination,
            record.type,
            record.name,
            record.details,
            record.additionalDetails,
            record.screen,
            record.properties,
        )
    }

    private companion object {
        const val TAG = "DummyShopEvents"
    }
}
