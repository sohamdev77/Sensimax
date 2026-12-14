package com.sohamdev77.sensimax.data

import com.sohamdev77.sensimax.model.GamePreset
import com.sohamdev77.sensimax.model.PlaystyleTier
import com.sohamdev77.sensimax.model.SensitivityProfile
import com.sohamdev77.sensimax.model.SupportedGame
import kotlin.math.roundToInt

/**
 * Curated game sensitivity presets and DPI scaling utilities.
 */
object SensimaxPresets {

    val allPresets: List<GamePreset> = listOf(
        GamePreset(
            id = "ff_rusher",
            game = SupportedGame.FREE_FIRE,
            tier = PlaystyleTier.RUSHER,
            name = "One-Tap Headshot",
            description = "High general drag speed tuned for close-range SMG & shotgun flicks.",
            recommendedDeviceTier = "Mid-Range / Flagship (90–120 Hz)",
            profile = SensitivityProfile(
                general = 98,
                redDot = 92,
                scope2x = 82,
                scope4x = 70,
                sniperScope = 52,
                freeLook = 80,
                gyroEnabled = false,
                gyroSensitivity = 120,
                targetDpi = 540,
                touchResponseBoost = 94
            )
        ),
        GamePreset(
            id = "ff_balanced",
            game = SupportedGame.FREE_FIRE,
            tier = PlaystyleTier.BALANCED,
            name = "Clash Squad Pro",
            description = "Controlled vertical drag with steady Red Dot tracking for mid-range ARs.",
            recommendedDeviceTier = "All Devices (60–120 Hz)",
            profile = SensitivityProfile(
                general = 90,
                redDot = 84,
                scope2x = 75,
                scope4x = 64,
                sniperScope = 48,
                freeLook = 72,
                gyroEnabled = false,
                gyroSensitivity = 100,
                targetDpi = 460,
                touchResponseBoost = 82
            )
        ),
        GamePreset(
            id = "bgmi_gyro",
            game = SupportedGame.BGMI_PUBG,
            tier = PlaystyleTier.GYRO_PRO,
            name = "Zero-Recoil Gyro",
            description = "4-finger claw + full gyroscope spray control for M416 4x/6x sprays.",
            recommendedDeviceTier = "90–120 Hz Gyro Devices",
            profile = SensitivityProfile(
                general = 88,
                redDot = 76,
                scope2x = 64,
                scope4x = 50,
                sniperScope = 36,
                freeLook = 85,
                gyroEnabled = true,
                gyroSensitivity = 265,
                targetDpi = 440,
                touchResponseBoost = 88
            )
        ),
        GamePreset(
            id = "bgmi_sniper",
            game = SupportedGame.BGMI_PUBG,
            tier = PlaystyleTier.SNIPER,
            name = "Bolt-Action Precision",
            description = "Damped scope sensitivity for steady long-range Kar98k & AWM headshots.",
            recommendedDeviceTier = "All Devices",
            profile = SensitivityProfile(
                general = 82,
                redDot = 68,
                scope2x = 56,
                scope4x = 42,
                sniperScope = 28,
                freeLook = 75,
                gyroEnabled = true,
                gyroSensitivity = 190,
                targetDpi = 411,
                touchResponseBoost = 76
            )
        ),
        GamePreset(
            id = "codm_rusher",
            game = SupportedGame.COD_MOBILE,
            tier = PlaystyleTier.RUSHER,
            name = "Ranked Hardpoint",
            description = "Snappy ADS transition and high camera acceleration for MP ranked.",
            recommendedDeviceTier = "90–144 Hz Flagship",
            profile = SensitivityProfile(
                general = 94,
                redDot = 86,
                scope2x = 72,
                scope4x = 58,
                sniperScope = 44,
                freeLook = 82,
                gyroEnabled = true,
                gyroSensitivity = 210,
                targetDpi = 480,
                touchResponseBoost = 90
            )
        ),
        GamePreset(
            id = "so2_tactical",
            game = SupportedGame.STANDOFF_2,
            tier = PlaystyleTier.SNIPER,
            name = "Crosshair Placement",
            description = "Low-accel tactical flick profile for AKR/M4 pixel holds.",
            recommendedDeviceTier = "120 Hz Displays",
            profile = SensitivityProfile(
                general = 74,
                redDot = 65,
                scope2x = 55,
                scope4x = 45,
                sniperScope = 38,
                freeLook = 68,
                gyroEnabled = false,
                gyroSensitivity = 140,
                targetDpi = 420,
                touchResponseBoost = 80
            )
        ),
        GamePreset(
            id = "ns_balanced",
            game = SupportedGame.NEW_STATE,
            tier = PlaystyleTier.BALANCED,
            name = "Troi All-Rounder",
            description = "Balanced ADS and gyro curve for New State Mobile engagements.",
            recommendedDeviceTier = "90 Hz+ Devices",
            profile = SensitivityProfile(
                general = 86,
                redDot = 78,
                scope2x = 66,
                scope4x = 54,
                sniperScope = 40,
                freeLook = 76,
                gyroEnabled = true,
                gyroSensitivity = 220,
                targetDpi = 440,
                touchResponseBoost = 84
            )
        )
    )

    fun presetsFor(game: SupportedGame): List<GamePreset> =
        allPresets.filter { it.game == game }

    fun defaultProfileFor(game: SupportedGame): SensitivityProfile =
        presetsFor(game).firstOrNull()?.profile ?: SensitivityProfile()

    /**
     * Computes an effective eDPI-style responsiveness index (0–100 scale) for UI telemetry.
     */
    fun computeResponsivenessIndex(profile: SensitivityProfile, deviceDpi: Int): Int {
        val dpiRatio = (profile.targetDpi.toFloat() / deviceDpi.coerceAtLeast(160))
            .coerceIn(0.6f, 1.8f)
        val raw = (profile.general * 0.45f + profile.redDot * 0.25f + profile.touchResponseBoost * 0.30f) *
            (0.75f + 0.25f * dpiRatio)
        return raw.roundToInt().coerceIn(1, 100)
    }

    /**
     * Formats a shareable text summary of the active sensitivity configuration.
     */
    fun formatShareSummary(game: SupportedGame, profile: SensitivityProfile): String = buildString {
        appendLine("Sensimax Profile — ${game.displayName}")
        appendLine("General: ${profile.general} | Red Dot: ${profile.redDot}")
        appendLine("2x: ${profile.scope2x} | 4x: ${profile.scope4x} | Sniper: ${profile.sniperScope} | Free Look: ${profile.freeLook}")
        appendLine("Gyroscope: ${if (profile.gyroEnabled) "${profile.gyroSensitivity}%" else "Off"} | Target DPI: ${profile.targetDpi}")
        append("Touch Boost: ${profile.touchResponseBoost}% • Designed & Developed by Soham Das (@sohamdev77)")
    }
}

