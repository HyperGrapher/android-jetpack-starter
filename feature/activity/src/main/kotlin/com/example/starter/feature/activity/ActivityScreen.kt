package com.example.starter.feature.activity

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.starter.core.model.nav.ActivityKey
import com.example.starter.core.ui.PlaceholderScreen

@Composable
fun ActivityScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.activity_placeholder_title),
        message = stringResource(R.string.activity_placeholder_hint),
        modifier = modifier,
    )
}

/** Registers this tab's root destination with the app's Navigation 3 host. */
fun EntryProviderScope<NavKey>.activityEntry() {
    entry<ActivityKey> { ActivityScreen() }
}
