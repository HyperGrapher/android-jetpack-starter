package com.example.starter.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.starter.core.model.nav.ProfileKey
import com.example.starter.core.ui.PlaceholderScreen

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.profile_placeholder_title),
        message = stringResource(R.string.profile_placeholder_hint),
        modifier = modifier,
    )
}

/** Registers this tab's root destination with the app's Navigation 3 host. */
fun EntryProviderScope<NavKey>.profileEntry() {
    entry<ProfileKey> { ProfileScreen() }
}
