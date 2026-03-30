package com.aps.sipsenseai.core.network

import com.aps.sipsenseai.feature.ai_chat.data.models.ChatRequest
import com.aps.sipsenseai.feature.ai_chat.data.models.ChatResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface AiApiService {
    @POST("chatgpt")
    suspend fun chat(
        @Body request: ChatRequest
    ): Response<ChatResponse>




}