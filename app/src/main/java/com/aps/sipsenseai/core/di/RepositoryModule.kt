package com.aps.sipsenseai.core.di


import com.aps.sipsenseai.feature.add_sip.data.repo_impl.AddSipRepoImpl
import com.aps.sipsenseai.feature.add_sip.domain.repo.AddSipRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindAddSipRepository(
        impl: AddSipRepoImpl
    ): AddSipRepo


}