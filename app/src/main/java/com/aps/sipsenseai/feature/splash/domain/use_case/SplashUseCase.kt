package com.aps.sipsenseai.feature.splash.domain.use_case

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.splash.domain.repo.SplashRepo
import jakarta.inject.Inject

class SplashUseCase @Inject constructor(private val splashRepo: SplashRepo) {
    suspend fun isSignedIn(): AppResult<Boolean> {
        return splashRepo.isSignedIn()
    }
}