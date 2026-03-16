package com.aps.sipsenseai.core.event_utils

import androidx.annotation.StringRes

sealed class UiEvent {
    data class ShowToast(@StringRes val message: Int) : UiEvent()

    data class Navigate(val route: String) : UiEvent()

    object NavigateBack : UiEvent()
}