package com.aps.sipsenseai.core.di

import com.aps.sipsenseai.feature.splash.data.data_source.SplashRemoteDataSource
import com.aps.sipsenseai.feature.splash.data.data_source.SplashRemoteDataSourceImpl
import com.aps.sipsenseai.feature.splash.data.repo_impl.SplashRepoImpl
import com.aps.sipsenseai.feature.splash.domain.repo.SplashRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class SplashModule {

    @Binds
    abstract fun bindSplashRepo(impl: SplashRepoImpl): SplashRepo

    @Binds
    abstract fun bindSplashRemoteDataSource(impl: SplashRemoteDataSourceImpl): SplashRemoteDataSource


}