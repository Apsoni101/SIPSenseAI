package com.aps.sipsenseai.feature.profile.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.profile.presentation.components.LogoutButton
import com.aps.sipsenseai.feature.profile.presentation.components.ProfileInfo
import com.aps.sipsenseai.feature.profile.presentation.components.ProfileScreenButton
import com.aps.sipsenseai.feature.profile.presentation.components.ProfileSectionCard
import com.aps.sipsenseai.feature.profile.presentation.components.ProfileSectionLabel
import com.aps.sipsenseai.feature.profile.presentation.components.StatsCard

@Composable
fun ProfileScreen(
    modifier: Modifier

) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.1f)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = stringResource(R.string.profile),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(16.dp))
            ProfileSectionCard(content = {
                ProfileInfo(
                    name = stringResource(R.string.arjun_sharma),
                    email = stringResource(R.string.arjun_sharma_email),
                    riskProfile = stringResource(R.string.moderate_risk_profile)
                )

            })
            Spacer(modifier = Modifier.height(16.dp))
            Row {

                StatsCard(modifier = Modifier.weight(1f), labelId = R.string.sips, value = "5")
                Spacer(modifier = Modifier.width(16.dp))
                StatsCard(modifier = Modifier.weight(1f), labelId = R.string.invested, value = "₹1.5L")

                Spacer(modifier = Modifier.width(16.dp))
                StatsCard(
                    modifier = Modifier.weight(1f), labelId = R.string.portfolio_age, value = "3.2 yrs"
                )

            }
            Spacer(modifier = Modifier.height(16.dp))
            ProfileSectionLabel(R.string.account_caps)
            Spacer(modifier = Modifier.height(14.dp))
            ProfileSectionCard(content = {

                ProfileScreenButton(
                    icon = R.drawable.profile_ic, stringId = R.string.personal_info, onClick = {})
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
                ProfileScreenButton(
                    icon = R.drawable.bank_accounts,
                    stringId = R.string.bank_accounts,
                    iconColor = colorResource(R.color.icon_blue),
                    onClick = {})
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))

                ProfileScreenButton(
                    icon = R.drawable.documents,
                    stringId = R.string.documents,
                    iconColor = colorResource(R.color.icon_purple),
                    onClick = {})
            })
            Spacer(modifier = Modifier.height(16.dp))

            ProfileSectionLabel(R.string.activity_caps)
            Spacer(modifier = Modifier.height(14.dp))

            ProfileSectionCard(content = {

                ProfileScreenButton(
                    icon = R.drawable.add, stringId = R.string.add_sip, onClick = {})
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
                ProfileScreenButton(
                    icon = R.drawable.goals,
                    stringId = R.string.my_goals,
                    iconColor = colorResource(R.color.icon_amber),
                    onClick = {})
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))

                ProfileScreenButton(
                    icon = R.drawable.notifications,
                    stringId = R.string.notifications,
                    iconColor = colorResource(R.color.error),
                    onClick = {})
            })
            Spacer(modifier = Modifier.height(16.dp))

            ProfileSectionLabel(R.string.preferences_caps)
            Spacer(modifier = Modifier.height(14.dp))

            ProfileSectionCard(content = {

                ProfileScreenButton(
                    icon = R.drawable.settings,
                    stringId = R.string.settings,
                    iconColor = colorResource(R.color.icon_gray),
                    onClick = {})
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
                ProfileScreenButton(
                    icon = R.drawable.shield,
                    stringId = R.string.security_and_privacy,
                    onClick = {})
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))

                ProfileScreenButton(
                    icon = R.drawable.support,
                    stringId = R.string.help_and_support,
                    iconColor = colorResource(R.color.icon_blue),
                    onClick = {})
            })
            Spacer(modifier = Modifier.height(28.dp))

            LogoutButton(onLogout = {})
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ProfilePreview() {
    SIPSenseAITheme() {
        ProfileScreen(
            modifier = Modifier
        )
    }
}