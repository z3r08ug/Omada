package com.z3r08ug.data.repository

import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.domain.repository.PhotosRepository
import com.z3r08ug.core.util.ResultOf
import com.z3r08ug.data.mapper.toDomain
import com.z3r08ug.network.FlickrApi
import com.z3r08ug.network.FlickrPhotosResponse
import com.z3r08ug.network.PhotosPageDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


class PhotosRepositoryImpl @Inject constructor(
    private val api: FlickrApi
) : PhotosRepository {
    private fun requireOk(response: FlickrPhotosResponse): PhotosPageDto {
        val stat = response.stat ?: "ok"
        val photos = response.photos

        if (stat != "ok" || photos == null) {
            val msg = response.message ?: "Unknown Flickr error"
            val code = response.code?.let { " (code $it)" } ?: ""
            throw IllegalStateException("Flickr $stat$code: $msg")
        }
        return photos
    }

    override suspend fun getRecent(page: Int, perPage: Int): ResultOf<Page<Photo>> =
        safeApi {
            val rsp = api.getRecentPhotos(page = page, perPage = perPage)
            val p = requireOk(rsp)
            ResultOf.Success(
                Page(
                    items = p.photos.map { it.toDomain() },
                    page = p.page,
                    perPage = p.perPage,
                    totalPages = p.totalPages
                )
            )
        }

    override suspend fun search(query: String, page: Int, perPage: Int): ResultOf<Page<Photo>> =
        safeApi {
            val rsp = api.searchPhotos(query = query, page = page, perPage = perPage)
            val p = requireOk(rsp)
            ResultOf.Success(
                Page(
                    items = p.photos.map { it.toDomain() },
                    page = p.page,
                    perPage = p.perPage,
                    totalPages = p.totalPages
                )
            )
        }

    private suspend fun <T> safeApi(block: suspend () -> ResultOf<T>): ResultOf<T> =
        withContext(Dispatchers.IO) {
            try {
                block()
            } catch (t: Throwable) {
                ResultOf.Error(t)
            }
        }
}