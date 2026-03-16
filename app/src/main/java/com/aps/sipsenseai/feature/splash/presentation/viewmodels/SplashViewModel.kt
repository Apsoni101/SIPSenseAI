package com.aps.sipsenseai.feature.splash.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.feature.splash.domain.use_case.SplashUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val splashUseCase: SplashUseCase
) : ViewModel() {

    private val _isSignedIn = MutableStateFlow<Boolean?>(null)
    val isSignedIn: StateFlow<Boolean?> = _isSignedIn.asStateFlow()

    init {
        checkSignedIn()
    }

     fun checkSignedIn() {
        viewModelScope.launch {
            when (val result = splashUseCase.isSignedIn()) {
                is AppResult.Success<Boolean> -> {
                    _isSignedIn.value = result.data
                }

                is AppResult.Error<*> -> {
                    _isSignedIn.value = false
                }

            }
        }
    }

}