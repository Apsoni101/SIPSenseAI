package com.aps.sipsenseai.core.debug

import org.json.JSONObject
import java.io.File

object DebugLog247771 {
    private const val LOG_PATH =
        "/Users/coditas/AndroidStudioProjects/SIPSenseAI/.cursor/debug-247771.log"

    @Synchronized
    fun log(
        runId: String,
        hypothesisId: String,
        location: String,
        message: String,
        data: Map<String, Any?> = emptyMap()
    ) {
        try {
            val payload = JSONObject(
                mapOf(
                    "sessionId" to "247771",
                    "runId" to runId,
                    "hypothesisId" to hypothesisId,
                    "location" to location,
                    "message" to message,
                    "data" to JSONObject(data),
                    "timestamp" to System.currentTimeMillis()
                )
            )
            File(LOG_PATH).appendText(payload.toString() + "\n")
        } catch (_: Throwable) {
            // Never crash the app for debug logging
        }
    }
}

