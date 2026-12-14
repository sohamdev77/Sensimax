package com.sohamdev77.sensimax.model

import kotlinx.serialization.Serializable

/**
 * Developer attribution constants used across Splash, About, and footer surfaces.
 */
object DeveloperInfo {
    const val DESIGNED_AND_DEVELOPED = "Designed & Developed by Soham Das"
    const val DEVELOPER_NAME = "Soham Das"
    const val GITHUB_HANDLE = "@sohamdev77"
    const val GITHUB_LABEL = "GitHub: @sohamdev77"
    const val GITHUB_URL = "https://github.com/sohamdev77"
    const val REPOSITORY_URL = "https://github.com/sohamdev77/Sensimax"
    const val LICENSE_NAME = "MIT License"
}

enum class SupportedGame(
    val id: String,
    val displayName: String,
    val shortName: String,
    val packageNames: List<String>,
    val category: String
) {
    FREE_FIRE(
        id = "free_fire",
        displayName = "Free Fire / FF MAX",
        shortName = "Free Fire",
        packageNames = listOf("com.dts.freefireth", "com.dts.freefiremax"),
        category = "Battle Royale"
    ),
    BGMI_PUBG(
        id = "bgmi_pubg",
        displayName = "BGMI / PUBG Mobile",
        shortName = "BGMI",
        packageNames = listOf("com.pubg.imobile", "com.tencent.ig"),
        category = "Battle Royale"
    ),
    COD_MOBILE(
        id = "codm",
        displayName = "Call of Duty: Mobile",
        shortName = "CODM",
        packageNames = listOf("com.activision.callofduty.shooter"),
        category = "FPS / BR"
    ),
    STANDOFF_2(
        id = "standoff2",
        displayName = "Standoff 2",
        shortName = "Standoff 2",
        packageNames = listOf("com.axlebolt.standoff2"),
        category = "Tactical FPS"
    ),
    NEW_STATE(
        id = "new_state",
        displayName = "New State Mobile",
        shortName = "New State",
        packageNames = listOf("com.pubg.newstate"),
        category = "Battle Royale"
    )
}

enum class PlaystyleTier(val label: String, val subtitle: String) {
    BALANCED("Balanced", "All-round recoil control & flicks"),
    RUSHER("Aggressive Rusher", "Fast close-quarters 180° turns"),
    SNIPER("Precision Sniper", "Low-jitter micro-tracking"),
    GYRO_PRO("Gyro Pro", "High-response 4-finger claw + gyro")
}

@Serializable
data class SensitivityProfile(
    val general: Int = 92,
    val redDot: Int = 84,
    val scope2x: Int = 74,
    val scope4x: Int = 62,
    val sniperScope: Int = 46,
    val freeLook: Int = 78,
    val gyroEnabled: Boolean = true,
    val gyroSensitivity: Int = 185,
    val targetDpi: Int = 480,
    val touchResponseBoost: Int = 85
)

data class GamePreset(
    val id: String,
    val game: SupportedGame,
    val tier: PlaystyleTier,
    val name: String,
    val description: String,
    val recommendedDeviceTier: String,
    val profile: SensitivityProfile
)

enum class ShizukuConnectionState {
    NOT_INSTALLED,
    INSTALLED_NOT_RUNNING,
    RUNNING_PERMISSION_NEEDED,
    READY
}

data class SystemDiagnostics(
    val shizukuState: ShizukuConnectionState = ShizukuConnectionState.NOT_INSTALLED,
    val usageAccessGranted: Boolean = false,
    val screenWidthPx: Int = 1080,
    val screenHeightPx: Int = 2400,
    val densityDpi: Int = 420,
    val refreshRateHz: Int = 120,
    val installedGames: Set<SupportedGame> = emptySet()
)

