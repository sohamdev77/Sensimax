package com.sohamdev77.sensimax.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sohamdev77.sensimax.BuildConfig
import com.sohamdev77.sensimax.model.DeveloperInfo
import com.sohamdev77.sensimax.ui.SensimaxUiState
import com.sohamdev77.sensimax.ui.components.AttributionFooter
import com.sohamdev77.sensimax.ui.components.SensimaxCard
import com.sohamdev77.sensimax.ui.theme.SensimaxColors

@Composable
fun SettingsScreen(
    uiState: SensimaxUiState,
    onToggleHaptics: (Boolean) -> Unit,
    onToggleAutoShizuku: (Boolean) -> Unit,
    onToggleTelemetryBanner: (Boolean) -> Unit,
    onOpenAbout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Settings",
            color = SensimaxColors.TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        SensimaxCard {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Studio Preferences",
                    color = SensimaxColors.ElectricCyan,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )

                PreferenceToggleRow(
                    title = "Haptic Slider Feedback",
                    subtitle = "Subtle tactile response when switching games or presets",
                    checked = uiState.hapticsEnabled,
                    onCheckedChange = onToggleHaptics
                )

                PreferenceToggleRow(
                    title = "Auto-Check Shizuku Bridge",
                    subtitle = "Inspect Shizuku and display telemetry on app launch",
                    checked = uiState.autoCheckShizuku,
                    onCheckedChange = onToggleAutoShizuku
                )

                PreferenceToggleRow(
                    title = "Show Telemetry Banner",
                    subtitle = "Display Responsiveness Index, Target DPI, and Hz on Studio",
                    checked = uiState.showTelemetryBanner,
                    onCheckedChange = onToggleTelemetryBanner
                )
            }
        }

        // App Settings -> About Sensimax
        SensimaxCard(
            modifier = Modifier.clickable { onOpenAbout() },
            accentBorder = SensimaxColors.ElectricCyan.copy(alpha = 0.4f)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = "About Sensimax",
                        tint = SensimaxColors.ElectricCyan
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "About Sensimax",
                            color = SensimaxColors.TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${DeveloperInfo.DESIGNED_AND_DEVELOPED} • v${BuildConfig.VERSION_NAME}",
                            color = SensimaxColors.TextSecondary,
                            fontSize = 12.sp
                        )
                        Text(
                            text = DeveloperInfo.GITHUB_LABEL,
                            color = SensimaxColors.ElectricCyan,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = "Open About Sensimax",
                    tint = SensimaxColors.TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f, fill = false))
        AttributionFooter(onDeveloperClick = onOpenAbout)
    }
}

@Composable
private fun PreferenceToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
                text = title,
                color = SensimaxColors.TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                color = SensimaxColors.TextMuted,
                fontSize = 12.sp
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = SensimaxColors.Obsidian,
                checkedTrackColor = SensimaxColors.ElectricCyan
            )
        )
    }
}

