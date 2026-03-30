package com.aps.sipsenseai.feature.ai_chat.data.models

import com.google.gson.annotations.SerializedName

data class ChatRequest(
    @SerializedName("messages") val messages: List<ChatMessage>,
    @SerializedName("web_access") val webAccess: Boolean = false
)