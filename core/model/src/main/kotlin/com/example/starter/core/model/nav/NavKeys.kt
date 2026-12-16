package com.example.starter.core.model.nav

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/** The five tab roots. Cross-feature navigation goes through keys defined here and wired in `app`. */
@Serializable
data object HomeKey : NavKey

@Serializable
data object SearchKey : NavKey

@Serializable
data object ActivityKey : NavKey

@Serializable
data object SavedKey : NavKey

@Serializable
data object ProfileKey : NavKey

/** Tab order in the tab bar. Home is first and is where Back goes from any other tab. */
val TopLevelKeys: List<NavKey> = listOf(HomeKey, SearchKey, ActivityKey, SavedKey, ProfileKey)
