package com.aps.sipsenseai.feature.auth.data.data_source

import com.aps.sipsenseai.core.firebase.FirebaseAuthService
import com.aps.sipsenseai.core.result.AppResult
import com.google.firebase.auth.FirebaseUser
import javax.inject.Inject

interface AuthRemoteDataSource {
    suspend fun signInWithEmailAndPassword(email: String, password: String): AppResult<FirebaseUser>
    suspend fun createUserWithEmailAndPassword(
        email: String,
        password: String,
        name: String,
    ): AppResult<FirebaseUser>
}

class AuthRemoteDataSourceImpl @Inject constructor(private val firebaseAuthService: FirebaseAuthService) :
    AuthRemoteDataSource {

    override suspend fun signInWithEmailAndPassword(email: String, password: String) =
        firebaseAuthService.signInWithEmailAndPassword(email, password)

    override suspend fun createUserWithEmailAndPassword(email: String, password: String,name: String) =
        firebaseAuthService.createUserWithEmailAndPassword(email, password,name)

}