package com.example.starter.feature.search

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.starter.core.model.nav.SearchKey
import com.example.starter.core.ui.PlaceholderScreen

@Composable
fun SearchScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.search_placeholder_title),
        message = stringResource(R.string.search_placeholder_hint),
        modifier = modifier,
    )
}

/** Registers this tab's root destination with the app's Navigation 3 host. */
fun EntryProviderScope<NavKey>.searchEntry() {
    entry<SearchKey> { SearchScreen() }
}
