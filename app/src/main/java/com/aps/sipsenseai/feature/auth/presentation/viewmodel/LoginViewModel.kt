package com.aps.sipsenseai.feature.auth.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.event_utils.UiEvent
import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.core.state_utils.UiState
import com.aps.sipsenseai.feature.auth.domain.entity.UserEntity
import com.aps.sipsenseai.feature.auth.domain.use_case.AuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class LoginViewModel @Inject constructor(private val authUseCase: AuthUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState<UserEntity>())
    val state = _uiState.asStateFlow()
    private val _uiEvents = MutableSharedFlow<UiEvent>()
    val event = _uiEvents.asSharedFlow()
    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    fun onEmailChange(value: String) {
        _email.value = value
    }

    fun onPasswordChange(value: String) {
        _password.value = value
    }

    fun login() {

        val error = validateInputs(_email.value, password.value)
        if (error != null) {
            _uiState.value = UiState(error = error)
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = UiState(isLoading = true)
            val result = authUseCase.signInWithEmailAndPassword(
                email = _email.value, password = password.value
            )
            when (result) {
                is AppResult.Success -> {
                    _uiState.value = UiState(isLoading = false)
                    _uiState.value = UiState(data = result.data)
                    _uiEvents.emit(UiEvent.ShowToast(R.string.login_success))
                }

                is AppResult.Error<*> -> {
                    _uiState.value = UiState(isLoading = false)
                    _uiEvents.emit(UiEvent.ShowToast(R.string.login_failed))
                }
            }
        }

    }

    private fun validateInputs(email: String, password: String): String? {

        if (email.isBlank()) return "Email cannot be empty"

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email)
                .matches()
        ) return "Invalid email address"

        if (password.isBlank()) return "Password cannot be empty"

        if (password.length < 6) return "Password must be at least 6 characters"

        return null
    }

}