package com.aps.sipsenseai.core.network

import com.aps.sipsenseai.feature.add_sip.data.model.FundSearchDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MfApiService {

    // GET /mf/search?q=axis
    @GET("mf/search")
    suspend fun searchFunds(
        @Query("q") query: String
    ): Response<List<FundSearchDto>>

    @GET("mf")
    suspend fun getAllSchemes(): Response<List<FundSearchDto>>
}