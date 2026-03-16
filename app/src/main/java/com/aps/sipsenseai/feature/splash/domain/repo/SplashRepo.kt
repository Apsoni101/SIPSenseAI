package com.aps.sipsenseai.feature.splash.domain.repo

import com.aps.sipsenseai.core.result.AppResult

interface SplashRepo {
     suspend fun isSignedIn() : AppResult<Boolean>
}