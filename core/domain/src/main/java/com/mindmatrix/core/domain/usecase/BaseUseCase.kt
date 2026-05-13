package com.mindmatrix.core.domain.usecase

import com.mindmatrix.core.domain.model.Result
import kotlinx.coroutines.flow.Flow

/**
 * Base interface for all Use Cases in the MindMatrix architecture.
 * Enforces a consistent contract: every use-case takes Params and emits a Result<T> Flow.
 */
interface UseCase<in Params, out T> {
    operator fun invoke(params: Params): Flow<Result<T>>
}

/**
 * Use-case variant for operations that require no parameters.
 */
interface NoParamUseCase<out T> {
    operator fun invoke(): Flow<Result<T>>
}

/**
 * Use-case variant for one-shot suspend operations (e.g., delete, logout).
 */
interface SuspendUseCase<in Params, out T> {
    suspend operator fun invoke(params: Params): Result<T>
}
