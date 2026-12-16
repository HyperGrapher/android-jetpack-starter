package com.example.starter.core.common

/** Result wrapper for operations whose failures need to be handled by the UI. */
sealed interface Outcome<out T> {
    data class Success<out T>(
        val value: T,
    ) : Outcome<T>

    data class Failure(
        val error: AppError,
    ) : Outcome<Nothing>
}

inline fun <T, R> Outcome<T>.map(transform: (T) -> R): Outcome<R> =
    when (this) {
        is Outcome.Success -> Outcome.Success(transform(value))
        is Outcome.Failure -> this
    }

fun <T> Outcome<T>.getOrNull(): T? = (this as? Outcome.Success)?.value

/** Common error categories; add app-specific cases only when the project needs them. */
sealed interface AppError {
    data object Network : AppError

    data object Unauthorized : AppError

    data object NotFound : AppError

    data class Validation(
        val field: String,
    ) : AppError

    data object Conflict : AppError

    data object Unknown : AppError
}
