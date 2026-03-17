package com.aps.sipsenseai.feature.profile.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R

@Composable
fun LogoutButton(
    onLogout: () -> Unit
) {
    val errorColor = MaterialTheme.colorScheme.error

    OutlinedButton(
        onClick = onLogout,
        modifier = Modifier
            .fillMaxWidth(),
        contentPadding = PaddingValues(vertical = 12.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, errorColor),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = errorColor.copy(alpha = 0.08f),
            contentColor = errorColor
        ),
    ) {
        Icon(
            painter = painterResource(R.drawable.log_out),
            contentDescription = stringResource(R.string.logout),
            Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(18.dp))
        Text(
            text = stringResource(R.string.logout),
            style = MaterialTheme.typography.titleMedium
        )
    }
}