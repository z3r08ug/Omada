package com.z3r08ug.core.domain.repository

import com.z3r08ug.core.domain.model.Page
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.core.util.ResultOf

interface PhotosRepository {
    suspend fun getRecent(page: Int, perPage: Int): ResultOf<Page<Photo>>
    suspend fun search(query: String, page: Int, perPage: Int): ResultOf<Page<Photo>>
}