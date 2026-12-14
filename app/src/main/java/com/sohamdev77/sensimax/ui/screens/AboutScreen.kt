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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sohamdev77.sensimax.BuildConfig
import com.sohamdev77.sensimax.model.DeveloperInfo
import com.sohamdev77.sensimax.model.SupportedGame
import com.sohamdev77.sensimax.system.ShizukuHelper
import com.sohamdev77.sensimax.ui.components.SensimaxCard
import com.sohamdev77.sensimax.ui.components.SensimaxLogo
import com.sohamdev77.sensimax.ui.theme.SensimaxColors

@Composable
fun AboutScreen(
    onBack: (() -> Unit)? = null
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (onBack != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = SensimaxColors.TextPrimary
                    )
                }
                Text(
                    text = "About Sensimax",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "About Sensimax",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Brand Identity Card
        SensimaxCard(accentBorder = SensimaxColors.ElectricCyan.copy(alpha = 0.45f)) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SensimaxLogo(size = 84.dp)
                Text(
                    text = "Sensimax",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Version ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                    color = SensimaxColors.ElectricCyan,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Precision sensitivity studio, DPI scaler, and non-root Shizuku companion for competitive mobile shooters.",
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Mandatory Developer Credit Card
        SensimaxCard(accentBorder = SensimaxColors.NeonEmerald.copy(alpha = 0.45f)) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "DEVELOPER",
                    color = SensimaxColors.NeonEmerald,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.4.sp
                )
                Text(
                    text = DeveloperInfo.DESIGNED_AND_DEVELOPED,
                    color = SensimaxColors.TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = DeveloperInfo.GITHUB_LABEL,
                    color = SensimaxColors.ElectricCyan,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable {
                        ShizukuHelper.openUrl(context, DeveloperInfo.GITHUB_URL)
                    }
                )
                Text(
                    text = DeveloperInfo.GITHUB_URL,
                    color = SensimaxColors.TextMuted,
                    fontSize = 12.sp,
                    modifier = Modifier.clickable {
                        ShizukuHelper.openUrl(context, DeveloperInfo.GITHUB_URL)
                    }
                )

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = { ShizukuHelper.openUrl(context, DeveloperInfo.GITHUB_URL) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SensimaxColors.ElectricCyan,
                        contentColor = SensimaxColors.Obsidian
                    )
                ) {
                    Icon(Icons.Rounded.OpenInNew, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Open GitHub Profile (@sohamdev77)", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { ShizukuHelper.openUrl(context, DeveloperInfo.REPOSITORY_URL) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Rounded.Code, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("View Sensimax Repository")
                }
            }
        }

        // Supported Games & License
        SensimaxCard {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Supported Titles",
                    color = SensimaxColors.TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = SupportedGame.entries.joinToString(" • ") { it.shortName },
                    color = SensimaxColors.TextSecondary,
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Open Source License: ${DeveloperInfo.LICENSE_NAME}",
                    color = SensimaxColors.TextMuted,
                    fontSize = 12.sp
                )
            }
        }
    }
}

