package com.aps.sipsenseai.feature.insights.domain.use_case

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import com.aps.sipsenseai.feature.ai_chat.data.models.ChatResponse
import com.aps.sipsenseai.feature.insights.domain.repo.InsightsRepo
import javax.inject.Inject


class InsightsUseCase @Inject constructor(
    private val repo: InsightsRepo
) {
    suspend fun getAllUsersSips(): AppResult<List<Sip>> {
        return repo.getAllUsersSips()
    }

    suspend fun getAiResponse(chat: String): AppResult<ChatResponse> {
        return repo.getAiResponse(chat)

    }

}