package com.example.interviewdummyshop.core.networking.legacy

import com.example.interviewdummyshop.core.networking.Outcome
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

/**
 * Extension function to bridge callback-based LegacyCall to coroutines.
 */
suspend fun <T> LegacyCall<T>.awaitOutcome(): Outcome<T> =
    suspendCancellableCoroutine { cont ->
        enqueue { outcome ->
            cont.resume(outcome)
        }
    }

