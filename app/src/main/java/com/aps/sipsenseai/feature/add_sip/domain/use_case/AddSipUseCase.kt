package com.aps.sipsenseai.feature.add_sip.domain.use_case

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.model.FundSearchDto
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import com.aps.sipsenseai.feature.add_sip.domain.repo.AddSipRepo
import javax.inject.Inject

class AddSipUseCase @Inject constructor(private val addSipRepo: AddSipRepo) {

    suspend fun search(query: String): AppResult<List<FundSearchDto>> {
        return addSipRepo.search(query = query)
    }

    suspend fun addSip(sip: Sip): AppResult<Boolean> {
        return addSipRepo.addSip(sip = sip)
    }

}