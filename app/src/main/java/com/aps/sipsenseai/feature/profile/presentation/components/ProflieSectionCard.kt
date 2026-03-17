package com.aps.sipsenseai.feature.profile.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileSectionCard(content: @Composable () -> Unit,modifier: Modifier = Modifier.padding(8.dp)) {
    Card(
        modifier = Modifier
            .fillMaxWidth(), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ), shape = CardDefaults.elevatedShape, elevation = CardDefaults.cardElevation(6.dp)
    ) {

        content()
    }
}