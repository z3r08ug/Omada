package com.z3r08ug.gallery.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.domain.usecase.GetRecentPhotos
import com.z3r08ug.core.domain.usecase.SearchPhotos
import com.z3r08ug.core.util.ResultOf
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GalleryViewModel @Inject constructor(
    private val getRecentPhotos: GetRecentPhotos,
    private val searchPhotos: SearchPhotos,
) : ViewModel() {
    private val _photos = MutableStateFlow<List<Photo>>(emptyList())
    val photos: StateFlow<List<Photo>> = _photos

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private var currentPage = 1
    private val perPage = 30 // Using a smaller number to better demo pagination
    private var currentQuery: String = ""
    private var isLastPageReached = false

    fun search(raw: String) {
        val newQuery = raw.trim()

        // Reset for a new search
        currentQuery = newQuery
        currentPage = 1
        isLastPageReached = false
        _photos.value = emptyList()
        loadMore()
    }

    fun loadMore() {
        if (isLoading.value || isLastPageReached) return

        viewModelScope.launch {
            _isLoading.value = true

            val result = if (currentQuery.isEmpty()) {
                getRecentPhotos(GetRecentPhotos.Params(page = currentPage, perPage = perPage))
            } else {
                searchPhotos(SearchPhotos.Params(query = currentQuery, page = currentPage, perPage = perPage))
            }

            when (result) {
                is ResultOf.Success -> {
                    val newPhotos = result.value.items
                    if (newPhotos.isEmpty()) {
                        isLastPageReached = true
                    } else {
                        _photos.value = _photos.value + newPhotos
                        currentPage++
                    }
                }
                is ResultOf.Error -> {
                    result.throwable.printStackTrace()
                    // Optionally expose error state to UI
                }
            }
            _isLoading.value = false
        }
    }
}
