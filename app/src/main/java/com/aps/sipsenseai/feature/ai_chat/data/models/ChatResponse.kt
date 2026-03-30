package com.aps.sipsenseai.feature.ai_chat.data.models

import com.google.gson.annotations.SerializedName

data class ChatResponse(
    @SerializedName("result") val result: String,
    @SerializedName("status") val status: Boolean,
    @SerializedName("server_code") val serverCode: String?
)
