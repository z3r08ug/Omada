package com.z3r08ug.core.domain.usecase

import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.domain.repository.PhotosRepository
import com.z3r08ug.core.util.ResultOf
import javax.inject.Inject

class SearchPhotosUseCase @Inject constructor(
    private val photosRepository: PhotosRepository,
)  : SearchPhotos {
    override suspend fun invoke(params: SearchPhotos.Params): ResultOf<Page<Photo>> =
        photosRepository.search(query = params.query, page = params.page, perPage = params.perPage)
}