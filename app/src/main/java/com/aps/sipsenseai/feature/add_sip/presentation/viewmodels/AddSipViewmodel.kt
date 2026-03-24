package com.aps.sipsenseai.feature.add_sip.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.event_utils.UiEvent
import com.aps.sipsenseai.core.extensions.toFormattedDate
import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.core.state_utils.UiState
import com.aps.sipsenseai.feature.add_sip.data.model.FundSearchDto
import com.aps.sipsenseai.feature.add_sip.data.model.Sip
import com.aps.sipsenseai.feature.add_sip.domain.use_case.AddSipUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddSipViewModel @Inject constructor(
    private val addSipUseCase: AddSipUseCase
) : ViewModel() {
    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    private val _uiState = MutableStateFlow(UiState<List<FundSearchDto>>())
    val state = _uiState.asStateFlow()

    private val _uiEvents = MutableSharedFlow<UiEvent>()
    val event = _uiEvents.asSharedFlow()

    private val _date = MutableStateFlow("")
    val date = _date.asStateFlow()

    private val _sipAmount = MutableStateFlow("")
    val sipAmount = _sipAmount.asStateFlow()

    private val _sip = MutableStateFlow(FundSearchDto("", ""))
    val sip = _sip.asStateFlow()
    private val _showDatePicker = MutableStateFlow(false)
    val showDatePicker = _showDatePicker.asStateFlow()

    private val _selectedDateMillis = MutableStateFlow<Long?>(null)
    val selectedDateMillis = _selectedDateMillis.asStateFlow()

    fun toggleDatePicker() {
        _showDatePicker.value = !_showDatePicker.value
    }

    fun dismissDatePicker() {
        _showDatePicker.value = false
    }

    fun onDateSelected(millis: Long?) {
        _selectedDateMillis.value = millis
        _date.value = millis?.toFormattedDate() ?: ""
        _showDatePicker.value = false
    }


    init {
        viewModelScope.launch {
            _query
                .debounce(400)
                .map { it.trim() }
                .distinctUntilChanged()
                .filter { it.isNotEmpty() }
                .collectLatest { q ->
                    if (q.length >= 3) search(q)
                }
        }
    }

    fun onQueryChange(value: String) {
        _query.value = value
    }

    fun onDateChange(value: String) {
        _date.value = value
    }


    fun onSipChange(value: String) {
        _sipAmount.value = value
    }

    fun onAddSip(value: FundSearchDto) {
        _sip.value = value
    }


    fun addSip() {
        viewModelScope.launch {
            _uiState.value = UiState(isLoading = true)

            if (_sip.value.schemeCode.isBlank()) {
                _uiEvents.emit(UiEvent.ShowToast(R.string.select_fund))
                _uiState.value = UiState(isLoading = false)
                return@launch
            }

            if (_sipAmount.value.isBlank()) {
                _uiEvents.emit(UiEvent.ShowToast(R.string.enter_amount))
                _uiState.value = UiState(isLoading = false)

                return@launch
            }

            if (_date.value.isBlank()) {
                _uiEvents.emit(UiEvent.ShowToast(R.string.select_date))
                _uiState.value = UiState(isLoading = false)

                return@launch
            }

            val result = addSipUseCase.addSip(
                Sip(
                    schemeCode = _sip.value.schemeCode,
                    schemeName = _sip.value.schemeName,
                    sipAmount = _sipAmount.value,
                    startDate = _date.value
                )
            )

            when (result) {
                is AppResult.Success -> {
                    _uiState.value = UiState(isLoading = false)
                    _uiEvents.emit(UiEvent.ShowToast(R.string.sip_added_successfully))
                    _uiEvents.emit(UiEvent.NavigateBack)
                }

                is AppResult.Error<*> -> {
                    _uiState.value = UiState(isLoading = false)
                    _uiEvents.emit(UiEvent.ShowToast(R.string.sip_adding_failed))
                }
            }
        }
    }

    private suspend fun search(query: String) {

        _uiState.value = UiState(isLoading = true)

        when (val res = addSipUseCase.search(query)) {
            is AppResult.Success -> {
                _uiState.value = UiState(data = res.data)
            }

            is AppResult.Error<*> -> {
                _uiState.value = UiState(error = res.message)
            }
        }
    }


}