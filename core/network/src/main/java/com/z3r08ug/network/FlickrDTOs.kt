package com.z3r08ug.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FlickrPhotosResponse(
    @SerialName("photos") val photos: PhotosPageDto? = null,
    val stat: String? = null,
    val code: Int? = null,
    val message: String? = null,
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
    val owner: String,
    val secret: String,
    val server: String,
    val farm: Int,
    val title: String,
    @SerialName("ispublic") val isPublic: Int = 1,
    @SerialName("isfriend") val isFriend: Int = 0,
    @SerialName("isfamily") val isFamily: Int = 0,
)