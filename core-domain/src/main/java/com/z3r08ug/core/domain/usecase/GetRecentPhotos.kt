package com.z3r08ug.core.domain.usecase

import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.util.ResultOf

interface GetRecentPhotos : SuspendUseCase<GetRecentPhotos.Params, ResultOf<Page<Photo>>> {
    data class Params(val page: Int, val perPage: Int)
}