package com.aps.sipsenseai.feature.auth.data.repo_impl

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.auth.data.data_source.AuthRemoteDataSource
import com.aps.sipsenseai.feature.auth.domain.entity.UserEntity
import com.aps.sipsenseai.feature.auth.domain.repo.AuthRepo
import javax.inject.Inject

class AuthRepoImpl @Inject constructor(private val authRemoteDataSource: AuthRemoteDataSource) :
    AuthRepo {
    override suspend fun signInWithEmailAndPassword(
        email: String,
        password: String
    ): AppResult<UserEntity> {
        val result = authRemoteDataSource.signInWithEmailAndPassword(email, password = password)
        return when (result) {
            is AppResult.Success -> AppResult.Success(
                UserEntity(
                    id = result.data.uid,
                    name = result.data.displayName ?: "",
                    email = result.data.email ?: ""
                )
            )

            is AppResult.Error<*> -> AppResult.Error<String>(message = result.message)
        }
    }

    override suspend fun createUserWithEmailAndPassword(
        email: String,
        password: String,
        name: String,
    ): AppResult<UserEntity> {
        val result =
            authRemoteDataSource.createUserWithEmailAndPassword(email = email, password = password,name=name)
        return when (result) {
            is AppResult.Success -> AppResult.Success(
                UserEntity(
                    id = result.data.uid,
                    name = result.data.displayName ?: "",
                    email = result.data.email ?: ""
                )
            )

            is AppResult.Error<*> -> AppResult.Error<String>(message = result.message)
        }
    }
}