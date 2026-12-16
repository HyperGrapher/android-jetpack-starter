package com.example.starter.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.starter.core.model.nav.HomeKey
import com.example.starter.core.ui.PlaceholderScreen

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.home_placeholder_title),
        message = stringResource(R.string.home_placeholder_hint),
        modifier = modifier,
    )
}

/** Registers this tab's root destination with the app's Navigation 3 host. */
fun EntryProviderScope<NavKey>.homeEntry() {
    entry<HomeKey> { HomeScreen() }
}
