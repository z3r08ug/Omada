package com.z3r08ug.core.domain.usecase

import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.domain.repository.PhotosRepository
import com.z3r08ug.core.util.ResultOf
import javax.inject.Inject

class GetRecentPhotosUseCase @Inject constructor(
    private val photosRepository: PhotosRepository,
) : GetRecentPhotos {
    override suspend fun invoke(params: GetRecentPhotos.Params): ResultOf<Page<Photo>> =
        photosRepository.getRecent(page = params.page, perPage = params.perPage)
}