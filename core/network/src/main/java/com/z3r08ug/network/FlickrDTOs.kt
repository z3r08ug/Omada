package com.z3r08ug.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FlickrPhotosResponse(
    @SerialName("photos") val photos: PhotosPageDto
)

@Serializable
data class PhotosPageDto(
    @SerialName("page") val page: Int,
    @SerialName("pages") val totalPages: Int,
    @SerialName("perpage") val perPage: Int,
    @SerialName("photo") val photos: List<PhotoDto>
)

@Serializable
data class PhotoDto(
    val id: String,
    val title: String,
    val farm: Int,
    val server: String,
    val secret: String
) {
    val imageUrl: String
        get() = "https://farm${farm}.staticflickr.com/${server}/${id}_${secret}.jpg"
}