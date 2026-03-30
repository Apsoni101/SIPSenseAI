package com.aps.sipsenseai.feature.insights.data.data_source

import com.aps.sipsenseai.core.firebase.FirebaseFirestoreService
import com.aps.sipsenseai.core.network.AiApiService
import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import com.aps.sipsenseai.feature.ai_chat.data.models.ChatMessage
import com.aps.sipsenseai.feature.ai_chat.data.models.ChatRequest
import com.aps.sipsenseai.feature.ai_chat.data.models.ChatResponse
import javax.inject.Inject

interface InsightsRemoteDataSource {
    suspend fun getAllUsersSips(): AppResult<List<Sip>>
    suspend fun getAiResponse(chat: String): AppResult<ChatResponse>

}

class InsightsRemoteDataSourceImpl @Inject constructor(
    private val apiService: AiApiService,
    private val firebaseFirestoreService: FirebaseFirestoreService
) : InsightsRemoteDataSource {
    override suspend fun getAllUsersSips(): AppResult<List<Sip>> {
        val result = firebaseFirestoreService.getCollection(
            collection = "userSips",
            clazz = Sip::class.java
        )

        return when (result) {
            is AppResult.Success<List<Sip>> -> {
                AppResult.Success(result.data)
            }

            is AppResult.Error<*> -> {
                AppResult.Error<String>(message = result.message)
            }
        }
    }

    override suspend fun getAiResponse(chat: String): AppResult<ChatResponse> {
        val chatMessage = ChatMessage(role = "user", content = chat)
        val chatRequest = ChatRequest(messages = listOf(chatMessage))

        return try {
            val response = apiService.chat(chatRequest)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    AppResult.Success(body)
                } else {
                    AppResult.Error<String>(
                        message = "Empty response body",
                        errorCode = response.code().toString()
                    )
                }
            } else {
                AppResult.Error<String>("Something went wrong")
            }
        } catch (e: Exception) {
            AppResult.Error<String>(message = " $e Something went wrong")

        }
    }


}