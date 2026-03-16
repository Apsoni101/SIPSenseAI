package com.aps.sipsenseai.feature.auth.domain.repo

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.auth.domain.entity.UserEntity

interface AuthRepo {
    suspend fun signInWithEmailAndPassword(email: String, password: String): AppResult<UserEntity>
    suspend fun createUserWithEmailAndPassword(
        email: String,
        password: String,
        name: String
    ): AppResult<UserEntity>

}