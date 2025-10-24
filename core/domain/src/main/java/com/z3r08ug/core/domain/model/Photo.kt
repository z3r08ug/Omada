package com.z3r08ug.core.domain.model

import kotlinx.serialization.Serializable

/**
 * Clean domain model for displaying photos in the grid and detail screens.
 * Derived from Flickr's photo JSON and the documented image URL format.
 */
@Serializable
data class Photo(
    val id: String,
    val title: String,
    val owner: String,
    val server: String,
    val secret: String,
) {
    /**
     * Fully-qualified image URL following Flickr's official format:
     * https://live.staticflickr.com/{server}/{id}_{secret}.jpg
     */
    val imageUrl: String
        get() = "https://live.staticflickr.com/$server/${id}_${secret}.jpg"
}
