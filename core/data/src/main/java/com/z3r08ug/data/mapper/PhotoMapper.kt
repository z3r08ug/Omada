package com.z3r08ug.data.mapper

import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.network.PhotoDto

fun PhotoDto.toDomain(): Photo = Photo(
    id = id,
    title = title,
    owner = owner,
    server = server,
    secret = secret,
)