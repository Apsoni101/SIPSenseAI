package com.aps.sipsenseai.feature.splash.data.repo_impl

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.splash.data.data_source.SplashRemoteDataSource
import com.aps.sipsenseai.feature.splash.domain.repo.SplashRepo
import javax.inject.Inject

class SplashRepoImpl @Inject constructor(private val splashRemoteDataSource: SplashRemoteDataSource) :
    SplashRepo {
    override suspend fun isSignedIn(): AppResult<Boolean> {
        return splashRemoteDataSource.isSignedIn()

    }

}