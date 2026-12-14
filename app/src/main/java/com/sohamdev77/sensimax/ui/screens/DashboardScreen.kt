package com.sohamdev77.sensimax.ui.screens

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sohamdev77.sensimax.data.SensimaxPresets
import com.sohamdev77.sensimax.model.SensitivityProfile
import com.sohamdev77.sensimax.model.SupportedGame
import com.sohamdev77.sensimax.ui.SensimaxUiState
import com.sohamdev77.sensimax.ui.components.AttributionFooter
import com.sohamdev77.sensimax.ui.components.SensimaxCard
import com.sohamdev77.sensimax.ui.components.SensitivitySliderRow
import com.sohamdev77.sensimax.ui.components.StatBadge
import com.sohamdev77.sensimax.ui.theme.SensimaxColors

@Composable
fun DashboardScreen(
    uiState: SensimaxUiState,
    onSelectGame: (SupportedGame) -> Unit,
    onUpdateProfile: ((SensitivityProfile) -> SensitivityProfile) -> Unit,
    onResetProfile: () -> Unit,
    onShowMessage: (String) -> Unit,
    onOpenAbout: () -> Unit
) {
    val clipboard = LocalClipboardManager.current
    val haptic = LocalHapticFeedback.current
    val profile = uiState.activeProfile

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Sensitivity Studio",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Active: ${uiState.selectedGame.displayName}",
                    color = SensimaxColors.ElectricCyan,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            Icon(
                imageVector = Icons.Rounded.Tune,
                contentDescription = null,
                tint = SensimaxColors.ElectricCyan
            )
        }

        // Game selector chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SupportedGame.entries.forEach { game ->
                val selected = game == uiState.selectedGame
                FilterChip(
                    selected = selected,
                    onClick = {
                        if (uiState.hapticsEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectGame(game)
                    },
                    label = {
                        Text(
                            text = game.shortName,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SensimaxColors.ElectricCyan.copy(alpha = 0.18f),
                        selectedLabelColor = SensimaxColors.ElectricCyan,
                        containerColor = SensimaxColors.CardDark,
                        labelColor = SensimaxColors.TextSecondary
                    )
                )
            }
        }

        // Telemetry summary row
        if (uiState.showTelemetryBanner) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatBadge(
                    label = "Responsiveness",
                    value = "${uiState.responsivenessIndex}/100",
                    accent = SensimaxColors.NeonEmerald,
                    modifier = Modifier.weight(1f)
                )
                StatBadge(
                    label = "Target DPI",
                    value = "${profile.targetDpi} dpi",
                    accent = SensimaxColors.ElectricCyan,
                    modifier = Modifier.weight(1f)
                )
                StatBadge(
                    label = "Display",
                    value = "${uiState.diagnostics.refreshRateHz} Hz",
                    accent = SensimaxColors.AmberGold,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Camera & Scope Sliders
        SensimaxCard {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Camera & Scope Sensitivity",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                SensitivitySliderRow(
                    label = "General / Camera",
                    value = profile.general,
                    onValueChange = { v -> onUpdateProfile { it.copy(general = v) } }
                )
                SensitivitySliderRow(
                    label = "Red Dot / Holo",
                    value = profile.redDot,
                    onValueChange = { v -> onUpdateProfile { it.copy(redDot = v) } }
                )
                SensitivitySliderRow(
                    label = "2x Scope",
                    value = profile.scope2x,
                    onValueChange = { v -> onUpdateProfile { it.copy(scope2x = v) } }
                )
                SensitivitySliderRow(
                    label = "4x Scope",
                    value = profile.scope4x,
                    onValueChange = { v -> onUpdateProfile { it.copy(scope4x = v) } }
                )
                SensitivitySliderRow(
                    label = "Sniper / AWM Scope",
                    value = profile.sniperScope,
                    onValueChange = { v -> onUpdateProfile { it.copy(sniperScope = v) } }
                )
                SensitivitySliderRow(
                    label = "Free Look",
                    value = profile.freeLook,
                    onValueChange = { v -> onUpdateProfile { it.copy(freeLook = v) } }
                )
            }
        }

        // Gyroscope & DPI Tuner
        SensimaxCard(accentBorder = SensimaxColors.ElectricCyan.copy(alpha = 0.35f)) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Gyroscope & DPI Scaling",
                            color = SensimaxColors.TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Device native DPI: ${uiState.diagnostics.densityDpi}",
                            color = SensimaxColors.TextMuted,
                            fontSize = 12.sp
                        )
                    }
                    Switch(
                        checked = profile.gyroEnabled,
                        onCheckedChange = { enabled ->
                            onUpdateProfile { it.copy(gyroEnabled = enabled) }
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = SensimaxColors.Obsidian,
                            checkedTrackColor = SensimaxColors.NeonEmerald
                        )
                    )
                }

                if (profile.gyroEnabled) {
                    SensitivitySliderRow(
                        label = "Gyroscope Sensitivity",
                        value = profile.gyroSensitivity,
                        valueRange = 50f..300f,
                        accentColor = SensimaxColors.NeonEmerald,
                        onValueChange = { v -> onUpdateProfile { it.copy(gyroSensitivity = v) } }
                    )
                }

                SensitivitySliderRow(
                    label = "Recommended Smallest Width (DPI)",
                    value = profile.targetDpi,
                    valueRange = 320f..720f,
                    unit = " dpi",
                    accentColor = SensimaxColors.AmberGold,
                    onValueChange = { v -> onUpdateProfile { it.copy(targetDpi = v) } }
                )

                SensitivitySliderRow(
                    label = "Touch Response Curve",
                    value = profile.touchResponseBoost,
                    valueRange = 40f..100f,
                    accentColor = SensimaxColors.ElectricCyan,
                    onValueChange = { v -> onUpdateProfile { it.copy(touchResponseBoost = v) } }
                )
            }
        }

        // Actions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = {
                    onResetProfile()
                    onShowMessage("Reset ${uiState.selectedGame.shortName} to default preset")
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Reset")
            }

            Button(
                onClick = {
                    val summary = SensimaxPresets.formatShareSummary(uiState.selectedGame, profile)
                    clipboard.setText(AnnotatedString(summary))
                    onShowMessage("Profile copied to clipboard")
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SensimaxColors.ElectricCyan,
                    contentColor = SensimaxColors.Obsidian
                )
            ) {
                Icon(Icons.Rounded.ContentCopy, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Copy Config", fontWeight = FontWeight.Bold)
            }
        }

        AttributionFooter(onDeveloperClick = onOpenAbout)
    }
}

