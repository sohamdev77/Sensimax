package com.sohamdev77.sensimax

import com.sohamdev77.sensimax.data.SensimaxPresets
import com.sohamdev77.sensimax.model.DeveloperInfo
import com.sohamdev77.sensimax.model.SensitivityProfile
import com.sohamdev77.sensimax.model.SupportedGame
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SensimaxPresetsTest {

    @Test
    fun everySupportedGameHasAtLeastOnePreset() {
        SupportedGame.entries.forEach { game ->
            val presets = SensimaxPresets.presetsFor(game)
            assertTrue("Expected at least one preset for ${game.displayName}", presets.isNotEmpty())
        }
    }

    @Test
    fun responsivenessIndexStaysWithinBounds() {
        val low = SensitivityProfile(general = 1, redDot = 1, touchResponseBoost = 1, targetDpi = 160)
        val high = SensitivityProfile(general = 100, redDot = 100, touchResponseBoost = 100, targetDpi = 900)

        val lowScore = SensimaxPresets.computeResponsivenessIndex(low, 420)
        val highScore = SensimaxPresets.computeResponsivenessIndex(high, 420)

        assertTrue(lowScore in 1..100)
        assertTrue(highScore in 1..100)
        assertTrue(highScore > lowScore)
    }

    @Test
    fun shareSummaryIncludesGameAndDeveloperAttribution() {
        val profile = SensimaxPresets.defaultProfileFor(SupportedGame.FREE_FIRE)
        val summary = SensimaxPresets.formatShareSummary(SupportedGame.FREE_FIRE, profile)

        assertTrue(summary.contains(SupportedGame.FREE_FIRE.displayName))
        assertTrue(summary.contains(DeveloperInfo.DEVELOPER_NAME))
        assertTrue(summary.contains(DeveloperInfo.GITHUB_HANDLE))
    }

    @Test
    fun developerInfoMatchesRequiredStrings() {
        assertEquals("Designed & Developed by Soham Das", DeveloperInfo.DESIGNED_AND_DEVELOPED)
        assertEquals("GitHub: @sohamdev77", DeveloperInfo.GITHUB_LABEL)
        assertEquals("https://github.com/sohamdev77", DeveloperInfo.GITHUB_URL)
    }
}

