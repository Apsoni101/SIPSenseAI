package com.aps.sipsenseai.feature.insights.domain.repo

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import com.aps.sipsenseai.feature.ai_chat.data.models.ChatResponse

interface InsightsRepo {
    suspend fun getAllUsersSips(): AppResult<List<Sip>>
    suspend fun getAiResponse(chat: String): AppResult<ChatResponse>

}