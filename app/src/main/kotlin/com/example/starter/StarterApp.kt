package com.example.starter

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.starter.core.model.nav.TopLevelKeys
import com.example.starter.feature.activity.activityEntry
import com.example.starter.feature.home.homeEntry
import com.example.starter.feature.profile.profileEntry
import com.example.starter.feature.saved.savedEntry
import com.example.starter.feature.search.searchEntry
import com.example.starter.shell.MainShell
import com.example.starter.shell.TabNavigator

/** Root of the app UI: five tab back stacks in a Navigation 3 host, under the floating tab bar. */
@Composable
fun StarterApp() {
    val stacks = TopLevelKeys.map { key -> rememberNavBackStack(key) }
    val currentIndex = rememberSaveable { mutableIntStateOf(0) }
    val navigator =
        remember(stacks, currentIndex) {
            @Suppress("UNCHECKED_CAST")
            TabNavigator(TopLevelKeys, stacks as List<MutableList<NavKey>>, currentIndex)
        }

    // At a tab root other than Home, Back goes to Home. At Home the handler is off and the system closes the app.
    BackHandler(enabled = navigator.canHandleBack && navigator.currentStack.size == 1) { navigator.back() }

    MainShell(selectedIndex = navigator.selectedIndex, onTabSelected = navigator::select) {
        NavDisplay(
            backStack = navigator.currentStack,
            onBack = { navigator.back() },
            entryDecorators =
                listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator(),
                ),
            entryProvider =
                entryProvider {
                    homeEntry()
                    searchEntry()
                    activityEntry()
                    savedEntry()
                    profileEntry()
                },
        )
    }
}
