package com.aps.sipsenseai.core.di


import com.aps.sipsenseai.feature.add_sip.data.data_source.AddSipDataSource
import com.aps.sipsenseai.feature.add_sip.data.data_source.AddSipDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {

    @Binds
    abstract fun bindAddSipDataSource(
        impl: AddSipDataSourceImpl
    ): AddSipDataSource

}