package com.z3r08ug.core.util

sealed interface ResultOf<out T> {
    data class Success<T>(val value: T) : ResultOf<T>
    data class Error(val throwable: Throwable) : ResultOf<Nothing>
}

inline fun <T> runCatchingResult(block: () -> T): ResultOf<T> =
    try {
        ResultOf.Success(block())
    } catch (t: Throwable) {
        ResultOf.Error(t)
    }