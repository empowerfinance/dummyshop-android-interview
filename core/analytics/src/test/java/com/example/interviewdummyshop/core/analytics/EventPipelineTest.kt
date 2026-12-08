package com.example.interviewdummyshop.core.analytics

import org.junit.Assert.assertEquals
import org.junit.Test

class EventPipelineTest {

    private class RecordingSink(override val destination: LogDestination) : EventSink {
        val records = mutableListOf<LogRecord>()
        override fun deliver(record: LogRecord) {
            records += record
        }
    }

    private val technicalHealth = RecordingSink(LogDestination.TECHNICAL_HEALTH)
    private val productAnalytics = RecordingSink(LogDestination.PRODUCT_ANALYTICS)
    private val pipeline = EventPipeline(setOf(technicalHealth, productAnalytics))

    @Test
    fun `events after a screen event carry that screen`() {
        pipeline.log(LogEvent.screen("productDetail"))
        pipeline.log(LogEvent.buttonTap("Refresh"))

        assertEquals(
            listOf("productDetail", "productDetail"),
            productAnalytics.records.map { it.screen },
        )
    }

    @Test
    fun `experiment events go to technical health and product analytics only`() {
        val sessionReplay = RecordingSink(LogDestination.SESSION_REPLAY)
        val pipeline = EventPipeline(setOf(technicalHealth, productAnalytics, sessionReplay))

        pipeline.log(LogEvent.experiment(name = "mobile.some-experiment", variant = "variant_a"))

        assertEquals(1, technicalHealth.records.size)
        assertEquals(1, productAnalytics.records.size)
        assertEquals(0, sessionReplay.records.size)
    }

    @Test
    fun `each destination gets the event once`() {
        pipeline.log(LogEvent.buttonTap("Refresh"))

        assertEquals(listOf("Refresh"), technicalHealth.records.map { it.name })
        assertEquals(listOf("Refresh"), productAnalytics.records.map { it.name })
    }
}
