package com.aps.sipsenseai.feature.add_sip.data.repo_impl

import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.data_source.AddSipDataSource
import com.aps.sipsenseai.feature.add_sip.data.model.FundSearchDto
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import com.aps.sipsenseai.feature.add_sip.domain.repo.AddSipRepo
import javax.inject.Inject

class AddSipRepoImpl @Inject constructor(
    private val addSipDataSource: AddSipDataSource
) : AddSipRepo {
    override suspend fun search(query: String): AppResult<List<FundSearchDto>> {
        return addSipDataSource.search(query = query)
    }

    override suspend fun addSip(sip: Sip): AppResult<Boolean> {
        return addSipDataSource.addSip(sip = sip)
    }

}