package com.example.interviewdummyshop.core.networking.legacy

import com.example.interviewdummyshop.core.networking.Outcome

/**
 * A cancellable, callback-based async operation, used by older SDK wrappers.
 */
interface LegacyCall<T> {
    fun enqueue(callback: (Outcome<T>) -> Unit)
    fun cancel()
}
