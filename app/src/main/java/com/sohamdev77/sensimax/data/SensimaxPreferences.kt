package com.sohamdev77.sensimax.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.sohamdev77.sensimax.model.SensitivityProfile
import com.sohamdev77.sensimax.model.SupportedGame
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.sensimaxDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "sensimax_prefs"
)

data class PersistedSettings(
    val selectedGame: SupportedGame = SupportedGame.FREE_FIRE,
    val profilesByGame: Map<String, SensitivityProfile> = emptyMap(),
    val hapticsEnabled: Boolean = true,
    val autoCheckShizuku: Boolean = true,
    val showTelemetryBanner: Boolean = true
)

class SensimaxPreferences(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }

    private object Keys {
        val SELECTED_GAME = stringPreferencesKey("selected_game")
        val PROFILES_JSON = stringPreferencesKey("profiles_json")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val AUTO_CHECK_SHIZUKU = booleanPreferencesKey("auto_check_shizuku")
        val SHOW_TELEMETRY = booleanPreferencesKey("show_telemetry_banner")
    }

    val settingsFlow: Flow<PersistedSettings> = context.sensimaxDataStore.data.map { prefs ->
        val gameId = prefs[Keys.SELECTED_GAME]
        val selectedGame = SupportedGame.entries.firstOrNull { it.id == gameId }
            ?: SupportedGame.FREE_FIRE
        val profilesJson = prefs[Keys.PROFILES_JSON]
        val profiles = if (profilesJson.isNullOrBlank()) {
            emptyMap()
        } else {
            runCatching { json.decodeFromString<Map<String, SensitivityProfile>>(profilesJson) }
                .getOrDefault(emptyMap())
        }
        PersistedSettings(
            selectedGame = selectedGame,
            profilesByGame = profiles,
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true,
            autoCheckShizuku = prefs[Keys.AUTO_CHECK_SHIZUKU] ?: true,
            showTelemetryBanner = prefs[Keys.SHOW_TELEMETRY] ?: true
        )
    }

    suspend fun setSelectedGame(game: SupportedGame) {
        context.sensimaxDataStore.edit { prefs ->
            prefs[Keys.SELECTED_GAME] = game.id
        }
    }

    suspend fun saveProfile(game: SupportedGame, profile: SensitivityProfile) {
        context.sensimaxDataStore.edit { prefs ->
            val current = prefs[Keys.PROFILES_JSON]?.let { raw ->
                runCatching { json.decodeFromString<Map<String, SensitivityProfile>>(raw) }
                    .getOrDefault(emptyMap())
            } ?: emptyMap()
            val updated = current.toMutableMap().apply { put(game.id, profile) }
            prefs[Keys.PROFILES_JSON] = json.encodeToString(updated)
        }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.sensimaxDataStore.edit { it[Keys.HAPTICS_ENABLED] = enabled }
    }

    suspend fun setAutoCheckShizuku(enabled: Boolean) {
        context.sensimaxDataStore.edit { it[Keys.AUTO_CHECK_SHIZUKU] = enabled }
    }

    suspend fun setShowTelemetryBanner(enabled: Boolean) {
        context.sensimaxDataStore.edit { it[Keys.SHOW_TELEMETRY] = enabled }
    }
}

