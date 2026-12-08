package com.example.interviewdummyshop.core.networking

sealed interface Outcome<out T> {
    data class Ok<T>(val value: T) : Outcome<T>
    data class Err(
        val message: String,
        val cause: Throwable? = null,
    ) : Outcome<Nothing>
}

