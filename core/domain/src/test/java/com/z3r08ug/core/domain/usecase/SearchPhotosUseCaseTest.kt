package com.z3r08ug.core.domain.usecase

import com.google.common.truth.Truth.assertThat
import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.domain.repository.PhotosRepository
import com.z3r08ug.core.util.ResultOf
import com.z3r08ug.testing.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

class SearchPhotosUseCaseTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository: PhotosRepository = mockk()
    private val useCase = SearchPhotosUseCase(repository)

    @Test
    fun `invoke returns success from repository`() = runTest {
        val photoList = listOf(Photo(id = "1", owner = "owner", secret = "secret", server = "server", title = "title"))
        val page = Page(items = photoList, page = 1, perPage = 1, totalPages = 1)
        val expectedResult = ResultOf.Success(page)
        coEvery { repository.search("query", 1, 10) } returns expectedResult

        val result = useCase(SearchPhotos.Params("query",1, 10))

        assertThat(result).isEqualTo(expectedResult)
    }

    @Test
    fun `invoke returns error from repository`() = runTest {
        val exception = RuntimeException("Test Exception")
        val expectedResult = ResultOf.Error(exception)
        coEvery { repository.search("query", 1, 10) } returns expectedResult

        val result = useCase(SearchPhotos.Params("query", 1, 10))

        assertThat(result).isEqualTo(expectedResult)
    }
}