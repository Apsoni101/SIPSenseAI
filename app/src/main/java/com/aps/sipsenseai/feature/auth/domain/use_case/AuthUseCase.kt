package com.aps.sipsenseai.feature.auth.domain.use_case

import com.aps.sipsenseai.feature.auth.domain.repo.AuthRepo
import jakarta.inject.Inject

class AuthUseCase @Inject constructor(private val authRepo: AuthRepo) {
    suspend fun createUserWithEmailAndPassword(email: String, password: String, name: String) =
        authRepo.createUserWithEmailAndPassword(email = email, password = password,name=name)

    suspend fun signInWithEmailAndPassword(email: String, password: String) =
        authRepo.signInWithEmailAndPassword(email = email, password = password)
}