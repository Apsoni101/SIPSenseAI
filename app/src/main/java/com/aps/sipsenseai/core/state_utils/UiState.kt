package com.aps.sipsenseai.core.state_utils

data class UiState<T>(
    val isLoading: Boolean = false,
    val data: T? = null,
    val error: String? = null
)