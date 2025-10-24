package com.z3r08ug.gallery.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.omada.feature.gallery.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun GalleryScreen(
    innerPadding: PaddingValues,
    viewModel: GalleryViewModel = hiltViewModel(),
    onPhotoClick: (Photo) -> Unit,
) {
    val photos by viewModel.photos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var query by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val listState = rememberLazyGridState()

    LaunchedEffect(Unit) {
        delay(100)
        focusRequester.requestFocus()
        keyboardController?.show()
    }

    // Effect for pagination
    LaunchedEffect(listState, isLoading) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .distinctUntilChanged()
            .collect { lastVisibleItemIndex ->
                if (lastVisibleItemIndex != null) {
                    val totalItems = photos.size
                    // Load more when the user is near the end of the list
                    // and not already loading. A threshold of 6 items (2 rows) seems reasonable.
                    if (totalItems > 0 && lastVisibleItemIndex >= totalItems - 6 && !isLoading) {
                        viewModel.loadMore()
                    }
                }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = {
                query = it
            },
            label = { Text(stringResource(R.string.search_photos)) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.spacing_medium))
                .focusRequester(focusRequester)
        )

        Button(
            onClick = {
                keyboardController?.hide()
                viewModel.search(query)
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = dimensionResource(id = R.dimen.spacing_medium))
        ) {
            Text(stringResource(R.string.search))
        }

        if (isLoading) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            state = listState,
            contentPadding = PaddingValues(dimensionResource(id = R.dimen.spacing_small)),
            modifier = Modifier.fillMaxSize()
        ) {
            items(photos) { photo ->
                PhotoGridItem(photo = photo, onPhotoClick = onPhotoClick)
            }
        }
    }
}

@Composable
fun PhotoGridItem(
    photo: Photo,
    onPhotoClick: (Photo) -> Unit
) {
    AsyncImage(
        model = photo.imageUrl,
        contentDescription = photo.title,
        modifier = Modifier
            .padding(dimensionResource(id = R.dimen.spacing_small))
            .aspectRatio(1f)
            .clickable { onPhotoClick(photo) }
    )
}
