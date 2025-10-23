package com.z3r08ug.core.domain.model

data class Page<T>(
    val items: List<T>,
    val page: Int,
    val perPage: Int,
    val totalPages: Int,
) {
    val canLoadMore: Boolean get() = page < totalPages
}
