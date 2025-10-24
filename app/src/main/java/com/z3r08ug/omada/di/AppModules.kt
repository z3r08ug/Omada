package com.z3r08ug.omada.di

import com.z3r08ug.core.domain.repository.PhotosRepository
import com.z3r08ug.core.domain.usecase.GetRecentPhotos
import com.z3r08ug.core.domain.usecase.GetRecentPhotosUseCase
import com.z3r08ug.core.domain.usecase.SearchPhotos
import com.z3r08ug.core.domain.usecase.SearchPhotosUseCase
import com.z3r08ug.data.repository.PhotosRepositoryImpl
import com.z3r08ug.network.FlickrApi
import com.z3r08ug.network.di.NetworkModule
import com.z3r08ug.omada.BuildConfig
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkProviders {
    @Provides
    fun provideFlickrApi(): FlickrApi = NetworkModule.createFlickrApi(BuildConfig.FLICKR_API_KEY)
}

@Module
@InstallIn(SingletonComponent::class)
abstract class BindingsModule {
    @Binds @Singleton
    abstract fun bindPhotosRepository(impl: PhotosRepositoryImpl): PhotosRepository

    @Binds @Singleton
    abstract fun bindGetRecentPhotos(impl: GetRecentPhotosUseCase): GetRecentPhotos

    @Binds @Singleton
    abstract fun bindSearchPhotos(impl: SearchPhotosUseCase): SearchPhotos
}