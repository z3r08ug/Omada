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
    private val perPage = 100

    fun search(raw: String) {
        val query = raw.trim()

        viewModelScope.launch {
            _isLoading.value = true
            _photos.value = emptyList()

            val result = if (query.isEmpty()) {
                // Empty → fallback to "recent"
                getRecentPhotos(GetRecentPhotos.Params(page = currentPage, perPage = perPage))
            } else {
                // Non-empty → perform "search"
                searchPhotos(SearchPhotos.Params(query = query, page = currentPage, perPage = perPage))
            }

            when (result) {
                is ResultOf.Success -> _photos.value = result.value.items
                is ResultOf.Error   -> result.throwable.printStackTrace()
            }

            _isLoading.value = false
        }
    }
}