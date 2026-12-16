package com.example.starter.shell

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.starter.R
import com.example.starter.core.designsystem.AppIcons
import com.example.starter.core.designsystem.AppTabBar
import com.example.starter.core.designsystem.AppTabItem
import com.example.starter.core.designsystem.AppTheme

/**
 * The shell: tab content full screen with the floating tab bar on top. Stateless, so screenshot tests
 * can render each tab without Navigation or Hilt.
 */
@Composable
fun MainShell(
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val tabs =
        listOf(
            AppTabItem(AppIcons.Home, stringResource(R.string.tab_home)),
            AppTabItem(AppIcons.Search, stringResource(R.string.tab_search)),
            AppTabItem(AppIcons.Activity, stringResource(R.string.tab_activity)),
            AppTabItem(AppIcons.Saved, stringResource(R.string.tab_saved)),
            AppTabItem(AppIcons.Profile, stringResource(R.string.tab_profile)),
        )
    Box(modifier = modifier.fillMaxSize().background(AppTheme.colors.bg)) {
        content()
        AppTabBar(
            items = tabs,
            selectedIndex = selectedIndex,
            onSelect = onTabSelected,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}
