package com.aps.sipsenseai.core.firebase

import com.aps.sipsenseai.core.result.AppResult
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirebaseFirestoreService @Inject constructor(
    private val firestore: FirebaseFirestore
) {

    suspend fun <T> getDocument(
        collection: String,
        documentId: String,
        clazz: Class<T>
    ): AppResult<T> {
        return try {
            val snapshot = firestore
                .collection(collection)
                .document(documentId)
                .get()
                .await()

            val data = snapshot.toObject(clazz)

            if (data != null) {
                AppResult.Success(data)
            } else {
                AppResult.Error<String>(message = "Document not found")
            }
        } catch (e: Exception) {
            AppResult.Error<String>(message = e.message ?: "Firestore error")
        }
    }

    suspend fun <T> getCollection(
        collection: String,
        clazz: Class<T>
    ): AppResult<List<T>> {
        return try {
            val snapshot = firestore
                .collection(collection)
                .get()
                .await()

            val data = snapshot.documents.mapNotNull { it.toObject(clazz) }

            AppResult.Success(data)
        } catch (e: Exception) {
            AppResult.Error<String>(message = e.message ?: "Firestore error")
        }
    }

    suspend fun <T> setDocument(
        collection: String,
        documentId: String,
        data: T
    ): AppResult<Boolean> {
        return try {
            firestore
                .collection(collection)
                .document(documentId)
                .set(data as Any)
                .await()

            AppResult.Success(true)
        } catch (e: Exception) {
            AppResult.Error<String>(message = e.message ?: "Firestore error")
        }
    }

    suspend fun <T> addDocument(
        collection: String,
        data: T
    ): AppResult<String> {
        return try {
            val docRef = firestore
                .collection(collection)
                .add(data as Any)
                .await()

            AppResult.Success(docRef.id)
        } catch (e: Exception) {
            AppResult.Error<String>(message = e.message ?: "Firestore error")
        }
    }


}