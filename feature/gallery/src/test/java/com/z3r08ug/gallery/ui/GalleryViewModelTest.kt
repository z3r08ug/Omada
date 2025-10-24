package com.z3r08ug.gallery.ui

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.domain.usecase.GetRecentPhotos
import com.z3r08ug.core.domain.usecase.SearchPhotos
import com.z3r08ug.core.util.ResultOf
import com.z3r08ug.testing.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class GalleryViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getRecentPhotos: GetRecentPhotos = mockk()
    private val searchPhotos: SearchPhotos = mockk()

    private lateinit var viewModel: GalleryViewModel

    @Before
    fun setUp() {
        viewModel = GalleryViewModel(getRecentPhotos, searchPhotos)
    }

    @Test
    fun `initial state is correct`() = runTest {
        assertThat(viewModel.photos.value).isEmpty()
        assertThat(viewModel.isLoading.value).isFalse()
    }

    @Test
    fun `search with empty query loads recent photos`() = runTest {
        val photoList = listOf(Photo(id = "1", title = "title", owner = "owner", secret = "secret", server = "server"))
        val page = Page(items = photoList, page = 1, perPage = 30, totalPages = 2)
        coEvery { getRecentPhotos(any()) } returns ResultOf.Success(page)

        viewModel.search("")

        viewModel.photos.test {
            assertThat(awaitItem()).isEqualTo(photoList)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `search with non-empty query loads search results`() = runTest {
        val photoList = listOf(Photo(id = "1", title = "title", owner = "owner", secret = "secret", server = "server"))
        val page = Page(items = photoList, page = 1, perPage = 30, totalPages = 2)
        coEvery { searchPhotos(any()) } returns ResultOf.Success(page)

        viewModel.search("query")

        viewModel.photos.test {
             assertThat(awaitItem()).isEqualTo(photoList)
             cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `loadMore fetches and appends next page`() = runTest {
        val photos1 = listOf(Photo(id = "1", title = "title1", owner = "owner", secret = "secret", server = "server"))
        val page1 = Page(items = photos1, page = 1, perPage = 30, totalPages = 2)
        coEvery { getRecentPhotos(GetRecentPhotos.Params(page = 1, perPage = 30)) } returns ResultOf.Success(page1)

        val photos2 = listOf(Photo(id = "2", title = "title2", owner = "owner", secret = "secret", server = "server"))
        val page2 = Page(items = photos2, page = 2, perPage = 30, totalPages = 2)
        coEvery { getRecentPhotos(GetRecentPhotos.Params(page = 2, perPage = 30)) } returns ResultOf.Success(page2)

        viewModel.photos.test {
            assertThat(awaitItem()).isEmpty()

            viewModel.search("")
            assertThat(awaitItem()).isEqualTo(photos1)

            viewModel.loadMore()
            assertThat(awaitItem()).isEqualTo(photos1 + photos2)
        }
    }
}
