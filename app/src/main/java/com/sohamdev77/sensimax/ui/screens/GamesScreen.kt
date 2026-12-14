package com.sohamdev77.sensimax.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sohamdev77.sensimax.data.SensimaxPresets
import com.sohamdev77.sensimax.model.GamePreset
import com.sohamdev77.sensimax.ui.SensimaxUiState
import com.sohamdev77.sensimax.ui.components.AttributionFooter
import com.sohamdev77.sensimax.ui.components.SensimaxCard
import com.sohamdev77.sensimax.ui.theme.SensimaxColors

@Composable
fun GamesScreen(
    uiState: SensimaxUiState,
    onApplyPreset: (GamePreset) -> Unit,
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
            text = "Supported Games & Presets",
            color = SensimaxColors.TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Apply tournament-tested sensitivity curves tuned for your display refresh rate.",
            color = SensimaxColors.TextSecondary,
            fontSize = 13.sp
        )

        SensimaxPresets.allPresets.forEach { preset ->
            val isInstalled = preset.game in uiState.diagnostics.installedGames
            SensimaxCard(
                accentBorder = if (preset.game == uiState.selectedGame) {
                    SensimaxColors.ElectricCyan.copy(alpha = 0.55f)
                } else {
                    SensimaxColors.CardBorder
                }
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = preset.game.displayName,
                                color = SensimaxColors.ElectricCyan,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = preset.name,
                                color = SensimaxColors.TextPrimary,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isInstalled) {
                                SensimaxColors.NeonEmerald.copy(alpha = 0.16f)
                            } else {
                                SensimaxColors.SurfaceDark
                            }
                        ) {
                            Text(
                                text = if (isInstalled) "Installed" else preset.tier.label,
                                color = if (isInstalled) SensimaxColors.NeonEmerald else SensimaxColors.AmberGold,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = preset.description,
                        color = SensimaxColors.TextSecondary,
                        fontSize = 13.sp
                    )

                    Text(
                        text = "Gen ${preset.profile.general} • Red Dot ${preset.profile.redDot} • 4x ${preset.profile.scope4x} • DPI ${preset.profile.targetDpi}",
                        color = SensimaxColors.TextMuted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = preset.recommendedDeviceTier,
                            color = SensimaxColors.TextMuted,
                            fontSize = 11.sp
                        )
                        Button(
                            onClick = { onApplyPreset(preset) },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SensimaxColors.ElectricCyan,
                                contentColor = SensimaxColors.Obsidian
                            )
                        ) {
                            Text("Apply Preset", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        AttributionFooter(onDeveloperClick = onOpenAbout)
    }
}

