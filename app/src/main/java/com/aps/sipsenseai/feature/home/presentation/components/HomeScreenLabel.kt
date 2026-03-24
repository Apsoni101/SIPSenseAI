package com.aps.sipsenseai.feature.home.presentation.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight

@Composable
fun HomeScreenLabel(labelId: Int) {
    Text(stringResource(labelId), fontWeight = FontWeight.Bold)

}