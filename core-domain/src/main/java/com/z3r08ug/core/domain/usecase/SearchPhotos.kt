package com.z3r08ug.core.domain.usecase

import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.util.ResultOf

interface SearchPhotos : SuspendUseCase<SearchPhotos.Params, ResultOf<Page<Photo>>> {
    data class Params(val query: String, val page: Int, val perPage: Int)
}