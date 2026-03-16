package com.aps.sipsenseai.core.di

import com.aps.sipsenseai.feature.auth.data.data_source.AuthRemoteDataSource
import com.aps.sipsenseai.feature.auth.data.data_source.AuthRemoteDataSourceImpl
import com.aps.sipsenseai.feature.auth.data.repo_impl.AuthRepoImpl
import com.aps.sipsenseai.feature.auth.domain.repo.AuthRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {

    @Binds
    abstract fun bindAuthRepo(
        impl: AuthRepoImpl
    ): AuthRepo

    @Binds
    abstract fun bindAuthDataSource(
        impl: AuthRemoteDataSourceImpl
    ): AuthRemoteDataSource

}