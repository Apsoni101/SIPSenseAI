package com.aps.sipsenseai.core.firebase

import com.aps.sipsenseai.core.result.AppResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.tasks.await
import javax.inject.Inject


class FirebaseAuthService @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {


    suspend fun signInWithEmailAndPassword(
        email: String, password: String
    ): AppResult<FirebaseUser> {
        return try {

            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()

            val user = result.user

            if (user != null) {
                AppResult.Success(user)
            } else {
                AppResult.Error<String>("Login failed")
            }
        } catch (e: Exception) {
            AppResult.Error<String>(message = e.message ?: "Login failed")
        } catch (e: FirebaseAuthException) {
            AppResult.Error<String>(message = e.message ?: "Login failed")
        }
    }

    suspend fun createUserWithEmailAndPassword(
        email: String, password: String, name: String
    ): AppResult<FirebaseUser> {
        return try {
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user
            if (user != null) {
                val profileUpdates = userProfileChangeRequest {
                    displayName = name
                }
                user.updateProfile(profileUpdates).await()
                AppResult.Success(user)
            } else {
                AppResult.Error<String>(message = "User Creation Failed")
            }
        } catch (e: FirebaseAuthException) {
            AppResult.Error<String>(message = e.message ?: "Firebase Auth Exception")

        } catch (e: Exception) {
            AppResult.Error<String>(message = e.message ?: "Exception")

        }
    }

    suspend fun signOut(): AppResult<Boolean> {
        return try {
            val result = firebaseAuth.signOut()
            AppResult.Success(true)
        } catch (e: FirebaseAuthException) {
            AppResult.Error<Boolean>(message = e.message ?: "Firebase Auth Exception")


        } catch (e: Exception) {
            AppResult.Error<Boolean>(message = e.message ?: "Auth Exception")

        }
    }

    suspend fun isSignedIn(): AppResult<Boolean> {
        return try {
            val result = firebaseAuth.currentUser != null
            AppResult.Success(result)
        } catch (e: FirebaseAuthException) {
            AppResult.Error<Boolean>(message = e.message ?: "Firebase Auth Exception")


        } catch (e: Exception) {
            AppResult.Error<Boolean>(message = e.message ?: "Auth Exception")

        }
    }

}