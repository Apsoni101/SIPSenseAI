package com.aps.sipsenseai.feature.splash.data.data_source

import com.aps.sipsenseai.core.firebase.FirebaseAuthService
import com.aps.sipsenseai.core.result.AppResult
import javax.inject.Inject

interface SplashRemoteDataSource {

    suspend fun isSignedIn(): AppResult<Boolean>

}

class SplashRemoteDataSourceImpl @Inject constructor(private val firebaseAuthService: FirebaseAuthService) :
    SplashRemoteDataSource {
    override suspend fun isSignedIn(): AppResult<Boolean> {
        return firebaseAuthService.isSignedIn()
    }


}