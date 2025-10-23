package com.z3r08ug.core.domain.usecase

interface SuspendUseCase<in P, out R> {
    suspend operator fun invoke(params: P): R
}