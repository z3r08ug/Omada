package com.z3r08ug.details.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import coil.compose.AsyncImage
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.omada.feature.details.R

@Composable
fun DetailsScreen(photo: Photo) {
    Column {
        AsyncImage(
            model = photo.imageUrl,
            contentDescription = photo.title,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = photo.title,
            modifier = Modifier.padding(dimensionResource(id = R.dimen.spacing_large))
        )
    }
}
