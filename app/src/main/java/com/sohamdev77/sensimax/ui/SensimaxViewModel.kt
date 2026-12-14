package com.sohamdev77.sensimax.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sohamdev77.sensimax.data.SensimaxPreferences
import com.sohamdev77.sensimax.data.SensimaxPresets
import com.sohamdev77.sensimax.model.GamePreset
import com.sohamdev77.sensimax.model.SensitivityProfile
import com.sohamdev77.sensimax.model.SupportedGame
import com.sohamdev77.sensimax.model.SystemDiagnostics
import com.sohamdev77.sensimax.system.ShizukuHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SensimaxUiState(
    val selectedGame: SupportedGame = SupportedGame.FREE_FIRE,
    val activeProfile: SensitivityProfile = SensimaxPresets.defaultProfileFor(SupportedGame.FREE_FIRE),
    val hapticsEnabled: Boolean = true,
    val autoCheckShizuku: Boolean = true,
    val showTelemetryBanner: Boolean = true,
    val diagnostics: SystemDiagnostics = SystemDiagnostics(),
    val responsivenessIndex: Int = 85
)

class SensimaxViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = SensimaxPreferences(application)
    private val diagnosticsFlow = MutableStateFlow(ShizukuHelper.collectDiagnostics(application))

    val uiState: StateFlow<SensimaxUiState> = combine(
        prefs.settingsFlow,
        diagnosticsFlow
    ) { persisted, diag ->
        val profile = persisted.profilesByGame[persisted.selectedGame.id]
            ?: SensimaxPresets.defaultProfileFor(persisted.selectedGame)
        SensimaxUiState(
            selectedGame = persisted.selectedGame,
            activeProfile = profile,
            hapticsEnabled = persisted.hapticsEnabled,
            autoCheckShizuku = persisted.autoCheckShizuku,
            showTelemetryBanner = persisted.showTelemetryBanner,
            diagnostics = diag,
            responsivenessIndex = SensimaxPresets.computeResponsivenessIndex(profile, diag.densityDpi)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SensimaxUiState(diagnostics = diagnosticsFlow.value)
    )

    fun selectGame(game: SupportedGame) {
        viewModelScope.launch {
            prefs.setSelectedGame(game)
        }
    }

    fun updateProfile(transform: (SensitivityProfile) -> SensitivityProfile) {
        val currentGame = uiState.value.selectedGame
        val updated = transform(uiState.value.activeProfile)
        viewModelScope.launch {
            prefs.saveProfile(currentGame, updated)
        }
    }

    fun applyPreset(preset: GamePreset) {
        viewModelScope.launch {
            prefs.setSelectedGame(preset.game)
            prefs.saveProfile(preset.game, preset.profile)
        }
    }

    fun resetActiveGameProfile() {
        val currentGame = uiState.value.selectedGame
        viewModelScope.launch {
            prefs.saveProfile(currentGame, SensimaxPresets.defaultProfileFor(currentGame))
        }
    }

    fun setHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch { prefs.setHapticsEnabled(enabled) }
    }

    fun setAutoCheckShizuku(enabled: Boolean) {
        viewModelScope.launch { prefs.setAutoCheckShizuku(enabled) }
    }

    fun setShowTelemetryBanner(enabled: Boolean) {
        viewModelScope.launch { prefs.setShowTelemetryBanner(enabled) }
    }

    fun refreshDiagnostics() {
        diagnosticsFlow.value = ShizukuHelper.collectDiagnostics(getApplication())
    }
}

