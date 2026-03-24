package com.aps.sipsenseai.feature.add_sip.domain.repo

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.model.FundSearchDto
import com.aps.sipsenseai.feature.add_sip.data.model.Sip

interface AddSipRepo{
     suspend fun search(query: String): AppResult<List<FundSearchDto>>
     suspend fun addSip(sip: Sip): AppResult<Boolean>
}