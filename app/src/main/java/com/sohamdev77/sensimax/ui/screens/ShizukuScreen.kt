package com.sohamdev77.sensimax.ui.screens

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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sohamdev77.sensimax.model.ShizukuConnectionState
import com.sohamdev77.sensimax.system.ShizukuHelper
import com.sohamdev77.sensimax.ui.SensimaxUiState
import com.sohamdev77.sensimax.ui.components.AttributionFooter
import com.sohamdev77.sensimax.ui.components.SensimaxCard
import com.sohamdev77.sensimax.ui.theme.SensimaxColors

@Composable
fun ShizukuScreen(
    uiState: SensimaxUiState,
    onRefreshDiagnostics: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val context = LocalContext.current
    val diag = uiState.diagnostics

    val (statusTitle, statusColor, statusDesc) = when (diag.shizukuState) {
        ShizukuConnectionState.READY -> Triple(
            "Shizuku Connected",
            SensimaxColors.NeonEmerald,
            "Privileged display & pointer tuning bridge is active."
        )
        ShizukuConnectionState.RUNNING_PERMISSION_NEEDED -> Triple(
            "Permission Required",
            SensimaxColors.AmberGold,
            "Shizuku is running. Grant Sensimax access inside the Shizuku app."
        )
        ShizukuConnectionState.INSTALLED_NOT_RUNNING -> Triple(
            "Shizuku Installed (Standby)",
            SensimaxColors.AmberGold,
            "Open Shizuku and start it via Wireless Debugging or ADB to enable privileged DPI helpers."
        )
        ShizukuConnectionState.NOT_INSTALLED -> Triple(
            "Shizuku Not Installed",
            SensimaxColors.TextSecondary,
            "Sensimax works in standard mode without Shizuku. Install Shizuku for optional ADB-level DPI & pointer helpers."
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Shizuku & Permissions",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Non-root system integration & device diagnostics",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
            }
            OutlinedButton(
                onClick = onRefreshDiagnostics,
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = "Refresh")
            }
        }

        // Shizuku status card
        SensimaxCard(accentBorder = statusColor.copy(alpha = 0.45f)) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (diag.shizukuState == ShizukuConnectionState.READY) {
                            Icons.Rounded.CheckCircle
                        } else {
                            Icons.Rounded.Security
                        },
                        contentDescription = null,
                        tint = statusColor
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = statusTitle,
                        color = statusColor,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = statusDesc,
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { ShizukuHelper.openShizukuOrDownload(context) },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SensimaxColors.ElectricCyan,
                            contentColor = SensimaxColors.Obsidian
                        )
                    ) {
                        Text(
                            text = if (diag.shizukuState == ShizukuConnectionState.NOT_INSTALLED) {
                                "Get Shizuku"
                            } else {
                                "Open Shizuku"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = { ShizukuHelper.openDeveloperOptions(context) },
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Rounded.Settings, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Dev Options")
                    }
                }
            }
        }

        // Usage Access card
        SensimaxCard {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (diag.usageAccessGranted) {
                                Icons.Rounded.CheckCircle
                            } else {
                                Icons.Rounded.Warning
                            },
                            contentDescription = null,
                            tint = if (diag.usageAccessGranted) {
                                SensimaxColors.NeonEmerald
                            } else {
                                SensimaxColors.AmberGold
                            }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Usage Access (Optional)",
                            color = SensimaxColors.TextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = if (diag.usageAccessGranted) "Granted" else "Not Granted",
                        color = if (diag.usageAccessGranted) {
                            SensimaxColors.NeonEmerald
                        } else {
                            SensimaxColors.AmberGold
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "Allows Sensimax to detect when a supported game is in the foreground.",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
                OutlinedButton(
                    onClick = { ShizukuHelper.openUsageAccessSettings(context) },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Configure Usage Access")
                }
            }
        }

        // Setup guide
        SensimaxCard {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Quick Shizuku Setup (No Root)",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "1. Install Shizuku from GitHub Releases or Google Play.",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
                Text(
                    text = "2. Enable Developer Options → Wireless Debugging.",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
                Text(
                    text = "3. Pair Shizuku with the 6-digit Wireless Debugging code and tap Start.",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
                Text(
                    text = "4. Or start via USB ADB: adb shell sh /sdcard/Android/data/moe.shizuku.privileged.api/start.sh",
                    color = SensimaxColors.ElectricCyan,
                    fontSize = 12.sp
                )
            }
        }

        // Device telemetry
        SensimaxCard {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Device Display Telemetry",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Resolution: ${diag.screenWidthPx} × ${diag.screenHeightPx} px",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
                Text(
                    text = "Density: ${diag.densityDpi} dpi • Refresh Rate: ${diag.refreshRateHz} Hz",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
            }
        }

        AttributionFooter(onDeveloperClick = onOpenAbout)
    }
}

