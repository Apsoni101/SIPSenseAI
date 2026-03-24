package com.aps.sipsenseai.feature.add_sip.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.event_utils.UiEvent
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.add_sip.presentation.components.AddSipFormLabel
import com.aps.sipsenseai.feature.add_sip.presentation.components.DatePickerField
import com.aps.sipsenseai.feature.add_sip.presentation.components.FundSearchBar
import com.aps.sipsenseai.feature.add_sip.presentation.viewmodels.AddSipViewModel
import com.aps.sipsenseai.feature.common.components.CustomCard
import com.aps.sipsenseai.feature.common.components.GradientButton
import com.aps.sipsenseai.feature.common.components.SIPSenseAiAppbar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSipScreen(
    onBackClick: () -> Unit = {},
    viewModel: AddSipViewModel = hiltViewModel()
) {

    val state = viewModel.state.collectAsState()
    val date = viewModel.date.collectAsState()
    val sipAmount = viewModel.sipAmount.collectAsState()
    val selectedFund = viewModel.sip.collectAsState().value
    val showDatePicker = viewModel.showDatePicker.collectAsState()

    val context = LocalContext.current



    LaunchedEffect(state.value) {
        viewModel.event.collect { event ->
            if (event is UiEvent.NavigateBack) {
                onBackClick()
            }
            if (event is UiEvent.ShowToast) {
                Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
            }
        }
    }


    Scaffold(
        topBar = {
            SIPSenseAiAppbar(onBackClick = onBackClick, titleId = R.string.add_sip)
        },
        modifier = Modifier.padding(10.dp)
    ) { paddingValues ->


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {

            CustomCard {
                Column(Modifier.padding(16.dp)) {

                    AddSipFormLabel(R.string.search_fund)

                    FundSearchBar(
                        query = viewModel.query.collectAsState().value,
                        onQueryChange = viewModel::onQueryChange,
                        results = state.value.data ?: emptyList(),
                        onItemClick = viewModel::onAddSip,
                        isLoading = state.value.isLoading,
                        error = state.value.error
                    )
                    Spacer(Modifier.height(12.dp))

                    if (selectedFund.schemeName.isNotBlank()) {
                        Text(
                            text = selectedFund.schemeName,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier
                                .padding(4.dp)
                                .fillMaxWidth()
                                .padding(4.dp)
                             ,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(Modifier.height(12.dp))

                    AddSipFormLabel(R.string.monthly_sip_amount)
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = sipAmount.value,
                        onValueChange = viewModel::onSipChange,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodySmall,
                        modifier = Modifier
                            .height(48.dp)
                            .padding(0.dp)
                            .fillMaxWidth()
                            .background(
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.06f),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.outline,
                                RoundedCornerShape(14.dp)
                            ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        leadingIcon = {
                            Icon(
                                painter = painterResource(R.drawable.rupee_ic),
                                contentDescription = stringResource(R.string.start_date),
                                modifier = Modifier.size(20.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                            )
                        },

                        shape = RoundedCornerShape(14.dp),
                    )
                    Spacer(Modifier.height(12.dp))

                    AddSipFormLabel(R.string.start_date)

                    Spacer(Modifier.height(12.dp))

                    DatePickerField(
                        dateValue = date.value,
                        showDatePicker = showDatePicker.value,
                        onToggleDatePicker = viewModel::toggleDatePicker,
                        onDismiss = viewModel::dismissDatePicker,
                        onDateSelected = viewModel::onDateSelected
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            GradientButton(
                labelId = R.string.save_investment,
                onClick = viewModel::addSip,
                isLoading = state.value.isLoading,
                enabled = !state.value.isLoading,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddSipScreenPreview() {
    SIPSenseAITheme {
        AddSipScreen()
    }
}