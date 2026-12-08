package com.example.interviewdummyshop.core.networking.legacy

import com.example.interviewdummyshop.core.networking.Outcome
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LegacyCallAwaitTest {

    @Test
    fun `awaitOutcome should cancel underlying call when coroutine is cancelled`() = runTest {
        val call = FakeLegacyCall<String>()

        val job = launch {
            // Never completes (fake call never invokes callback)
            call.awaitOutcome()
        }
        runCurrent()

        job.cancel()
        advanceUntilIdle()

        assertTrue(call.cancelCalled)
    }
}

private class FakeLegacyCall<T> : LegacyCall<T> {
    var cancelCalled: Boolean = false
        private set

    override fun enqueue(callback: (Outcome<T>) -> Unit) {
        // Intentionally never calls back.
    }

    override fun cancel() {
        cancelCalled = true
    }
}

