package com.aps.sipsenseai.feature.insights.data.repo_impl

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import com.aps.sipsenseai.feature.ai_chat.data.models.ChatResponse
import com.aps.sipsenseai.feature.insights.data.data_source.InsightsRemoteDataSource
import com.aps.sipsenseai.feature.insights.domain.repo.InsightsRepo
import javax.inject.Inject

class InsightsRepoImpl @Inject constructor(
    private val remoteDataSource: InsightsRemoteDataSource
) : InsightsRepo {
    override suspend fun getAllUsersSips(): AppResult<List<Sip>> {
        return remoteDataSource.getAllUsersSips()
    }

    override suspend fun getAiResponse(chat: String): AppResult<ChatResponse> {
        return remoteDataSource.getAiResponse(chat)

    }

}