package com.aps.sipsenseai.feature.add_sip.data.data_source

import com.aps.sipsenseai.core.firebase.FirebaseFirestoreService
import com.aps.sipsenseai.core.network.MfApiService
import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.add_sip.data.model.FundSearchDto
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import javax.inject.Inject

interface AddSipDataSource {
    suspend fun search(query: String): AppResult<List<FundSearchDto>>
    suspend fun addSip(sip: Sip): AppResult<Boolean>
}

class AddSipDataSourceImpl @Inject constructor(
    private val apiService: MfApiService,
    private val firestoreService: FirebaseFirestoreService
) : AddSipDataSource {

    override suspend fun search(query: String): AppResult<List<FundSearchDto>> {
        return try {
            val response = apiService.searchFunds(query)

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
                val errorMsg = response.errorBody()?.string()

                AppResult.Error<String>(
                    message = errorMsg?.takeIf { it.isNotBlank() }
                        ?: mapHttpError(response.code()),
                    errorCode = response.code().toString()
                )
            }

        } catch (e: Exception) {
            AppResult.Error<String>(
                message = e.message ?: "Network error",
                errorCode = "NETWORK_EXCEPTION"
            )
        }
    }

    override suspend fun addSip(sip: Sip): AppResult<Boolean> {
        return when (val result =
            firestoreService.addDocument(collection = "userSips", data = sip)) {
            is AppResult.Success -> {
                AppResult.Success(true)
            }

            is AppResult.Error<*> -> {
                AppResult.Error<String>(message = result.message)
            }

        }
    }


    private fun mapHttpError(code: Int): String {
        return when (code) {
            400 -> "Bad request"
            401 -> "Unauthorized"
            403 -> "Forbidden"
            404 -> "Not found"
            500 -> "Server error"
            else -> "Something went wrong"
        }
    }
}