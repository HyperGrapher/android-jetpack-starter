package com.example.starter.shell

import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.example.starter.core.testing.ScreenshotDevice
import com.example.starter.core.testing.ScreenshotLocale
import com.example.starter.core.testing.captureScreen
import com.example.starter.feature.activity.ActivityScreen
import com.example.starter.feature.home.HomeScreen
import com.example.starter.feature.profile.ProfileScreen
import com.example.starter.feature.saved.SavedScreen
import com.example.starter.feature.search.SearchScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35])
class MainShellScreenshotTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val tabs: List<Pair<String, @androidx.compose.runtime.Composable () -> Unit>> =
        listOf(
            "home" to { HomeScreen() },
            "search" to { SearchScreen() },
            "activity" to { ActivityScreen() },
            "saved" to { SavedScreen() },
            "profile" to { ProfileScreen() },
        )

    private fun capture(
        index: Int,
        device: ScreenshotDevice,
        locale: ScreenshotLocale,
    ) {
        val (name, screen) = tabs[index]
        composeRule.captureScreen("MainShell_$name", device, locale) {
            MainShell(selectedIndex = index, onTabSelected = {}) { screen() }
        }
    }

    @Test fun home_modern_en() = capture(0, ScreenshotDevice.Modern, ScreenshotLocale.En)

    @Test fun search_modern_en() = capture(1, ScreenshotDevice.Modern, ScreenshotLocale.En)

    @Test fun activity_modern_en() = capture(2, ScreenshotDevice.Modern, ScreenshotLocale.En)

    @Test fun saved_modern_en() = capture(3, ScreenshotDevice.Modern, ScreenshotLocale.En)

    @Test fun profile_modern_en() = capture(4, ScreenshotDevice.Modern, ScreenshotLocale.En)

    @Test fun home_small_de() = capture(0, ScreenshotDevice.Small, ScreenshotLocale.De)

    @Test fun search_small_de() = capture(1, ScreenshotDevice.Small, ScreenshotLocale.De)

    @Test fun activity_small_de() = capture(2, ScreenshotDevice.Small, ScreenshotLocale.De)

    @Test fun saved_small_de() = capture(3, ScreenshotDevice.Small, ScreenshotLocale.De)

    @Test fun profile_small_de() = capture(4, ScreenshotDevice.Small, ScreenshotLocale.De)
}
