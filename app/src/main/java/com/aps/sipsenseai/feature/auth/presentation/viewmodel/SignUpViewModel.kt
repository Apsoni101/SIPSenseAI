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
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SignUpViewModel @Inject constructor(private val authUseCase: AuthUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState<UserEntity>())
    val state = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val event = _uiEvent.asSharedFlow()

    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()
    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()
    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()
    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword = _confirmPassword.asStateFlow()


    fun onEmailChange(value: String) {
        _email.value = value
    }

    fun onPasswordChange(value: String) {
        _password.value = value
    }

    fun onConfirmPasswordChange(value: String) {
        _confirmPassword.value = value
    }

    fun onNameChange(value: String) {
        _name.value = value
    }


    fun signUp() {
        _uiState.value = UiState(isLoading = true)
        val validationError = validateInput()

        if (validationError != null) {
            _uiState.value = UiState(error = validationError)
            return
        }
        viewModelScope.launch {
            val result = authUseCase.createUserWithEmailAndPassword(
                email = email.value, password = password.value, name = name.value
            )
            when (result) {
                is AppResult.Success<UserEntity> -> {
                    _uiState.value = UiState(isLoading = false)
                    _uiState.value = UiState(data = result.data)
                    _uiEvent.emit(UiEvent.ShowToast(R.string.login_success))
                }

                is AppResult.Error<*> -> {
                    _uiState.value = UiState(isLoading = false)
                    _uiState.value = UiState(error = result.message)
                    _uiEvent.emit(UiEvent.ShowToast(R.string.login_failed))

                }
            }
        }
    }

    private fun validateInput(): String? {

        if (name.value.isBlank()) {
            return "Name cannot be empty"
        }

        if (email.value.isBlank()) {
            return "Email cannot be empty"
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.value).matches()) {
            return "Invalid email format"
        }

        if (password.value.length < 6) {
            return "Password must be at least 6 characters"
        }

        if (password.value != confirmPassword.value) {
            return "Passwords do not match"
        }

        return null
    }
}