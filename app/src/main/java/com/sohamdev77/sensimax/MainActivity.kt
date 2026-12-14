package com.sohamdev77.sensimax

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Games
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sohamdev77.sensimax.ui.SensimaxViewModel
import com.sohamdev77.sensimax.ui.screens.AboutScreen
import com.sohamdev77.sensimax.ui.screens.DashboardScreen
import com.sohamdev77.sensimax.ui.screens.GamesScreen
import com.sohamdev77.sensimax.ui.screens.SettingsScreen
import com.sohamdev77.sensimax.ui.screens.ShizukuScreen
import com.sohamdev77.sensimax.ui.screens.SplashScreen
import com.sohamdev77.sensimax.ui.theme.SensimaxColors
import com.sohamdev77.sensimax.ui.theme.SensimaxTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SensimaxTheme {
                SensimaxApp()
            }
        }
    }
}

private enum class SensimaxTab(
    val label: String,
    val icon: ImageVector
) {
    STUDIO("Studio", Icons.Rounded.Tune),
    GAMES("Games", Icons.Rounded.Games),
    SHIZUKU("Shizuku", Icons.Rounded.Security),
    SETTINGS("Settings", Icons.Rounded.Settings)
}

@Composable
fun SensimaxApp(
    viewModel: SensimaxViewModel = viewModel()
) {
    var showSplash by rememberSaveable { mutableStateOf(true) }
    var activeTab by rememberSaveable { mutableStateOf(SensimaxTab.STUDIO) }
    var showingAboutPage by rememberSaveable { mutableStateOf(false) }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun showMessage(msg: String) {
        scope.launch {
            snackbarHostState.showSnackbar(msg)
        }
    }

    if (showSplash) {
        SplashScreen(onSplashComplete = { showSplash = false })
        return
    }

    Scaffold(
        containerColor = SensimaxColors.Obsidian,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            if (!showingAboutPage) {
                NavigationBar(
                    containerColor = SensimaxColors.SurfaceDark
                ) {
                    SensimaxTab.entries.forEach { tab ->
                        val selected = tab == activeTab
                        NavigationBarItem(
                            selected = selected,
                            onClick = { activeTab = tab },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = SensimaxColors.ElectricCyan,
                                selectedTextColor = SensimaxColors.ElectricCyan,
                                indicatorColor = SensimaxColors.ElectricCyan.copy(alpha = 0.14f),
                                unselectedIconColor = SensimaxColors.TextMuted,
                                unselectedTextColor = SensimaxColors.TextMuted
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (showingAboutPage) {
                AboutScreen(onBack = { showingAboutPage = false })
            } else {
                when (activeTab) {
                    SensimaxTab.STUDIO -> DashboardScreen(
                        uiState = uiState,
                        onSelectGame = viewModel::selectGame,
                        onUpdateProfile = viewModel::updateProfile,
                        onResetProfile = viewModel::resetActiveGameProfile,
                        onShowMessage = ::showMessage,
                        onOpenAbout = { showingAboutPage = true }
                    )
                    SensimaxTab.GAMES -> GamesScreen(
                        uiState = uiState,
                        onApplyPreset = { preset ->
                            viewModel.applyPreset(preset)
                            activeTab = SensimaxTab.STUDIO
                            showMessage("Applied ${preset.name} for ${preset.game.shortName}")
                        },
                        onOpenAbout = { showingAboutPage = true }
                    )
                    SensimaxTab.SHIZUKU -> ShizukuScreen(
                        uiState = uiState,
                        onRefreshDiagnostics = {
                            viewModel.refreshDiagnostics()
                            showMessage("Diagnostics refreshed")
                        },
                        onOpenAbout = { showingAboutPage = true }
                    )
                    SensimaxTab.SETTINGS -> SettingsScreen(
                        uiState = uiState,
                        onToggleHaptics = viewModel::setHapticsEnabled,
                        onToggleAutoShizuku = viewModel::setAutoCheckShizuku,
                        onToggleTelemetryBanner = viewModel::setShowTelemetryBanner,
                        onOpenAbout = { showingAboutPage = true }
                    )
                }
            }
        }
    }
}

