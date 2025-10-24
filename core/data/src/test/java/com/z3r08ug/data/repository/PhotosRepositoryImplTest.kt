package com.z3r08ug.data.repository

import com.google.common.truth.Truth.assertThat
import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.util.ResultOf
import com.z3r08ug.network.FlickrApi
import com.z3r08ug.network.FlickrPhotosResponse
import com.z3r08ug.network.PhotoDto
import com.z3r08ug.network.PhotosPageDto
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class PhotosRepositoryImplTest {

    private lateinit var repository: PhotosRepositoryImpl
    private val api: FlickrApi = mockk()

    @Before
    fun setUp() {
        repository = PhotosRepositoryImpl(api)
    }

    @Test
    fun `getRecent success response returns success with photos`() = runTest {
        val photoDto = PhotoDto(id = "1", owner = "owner", secret = "secret", server = "server", title = "title", farm = 1)
        val photosPageDto = PhotosPageDto(page = 1, totalPages = 1, perPage = 1, photos = listOf(photoDto))
        val response = FlickrPhotosResponse(stat = "ok", photos = photosPageDto)
        coEvery { api.getRecentPhotos(any(), any()) } returns response

        val result = repository.getRecent(1, 10)

        assertThat(result).isInstanceOf(ResultOf.Success::class.java)
        val successResult = result as ResultOf.Success<Page<Photo>>
        assertThat(successResult.value.items).hasSize(1)
        assertThat(successResult.value.items[0].id).isEqualTo("1")
    }

    @Test
    fun `search success response returns success with photos`() = runTest {
        val photoDto = PhotoDto(id = "1", owner = "owner", secret = "secret", server = "server", title = "title", farm = 1)
        val photosPageDto = PhotosPageDto(page = 1, totalPages = 1, perPage = 1, photos = listOf(photoDto))
        val response = FlickrPhotosResponse(stat = "ok", photos = photosPageDto)
        coEvery { api.searchPhotos(any(), any(), any()) } returns response

        val result = repository.search("query", 1, 10)

        assertThat(result).isInstanceOf(ResultOf.Success::class.java)
        val successResult = result as ResultOf.Success<Page<Photo>>
        assertThat(successResult.value.items).hasSize(1)
        assertThat(successResult.value.items[0].id).isEqualTo("1")
    }

    @Test
    fun `getRecent error response returns error`() = runTest {
        val response = FlickrPhotosResponse(stat = "fail", photos = null, code = 100, message = "Invalid API Key")
        coEvery { api.getRecentPhotos(any(), any()) } returns response

        val result = repository.getRecent(1, 10)

        assertThat(result).isInstanceOf(ResultOf.Error::class.java)
    }
}
