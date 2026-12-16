package com.example.starter.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.example.starter.core.designsystem.AppTabBarDefaults
import com.example.starter.core.designsystem.AppTheme

/**
 * Stand-in for a tab that is built in a later milestone. Scrolls like every screen and keeps clear of
 * the floating tab bar.
 */
@Composable
fun PlaceholderScreen(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
) {
    val spacing = AppTheme.spacing
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(AppTheme.colors.bg)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = spacing.s5)
                .padding(top = spacing.s8, bottom = AppTabBarDefaults.contentBottomPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(spacing.s2),
    ) {
        Text(
            text = title,
            style = AppTheme.type.title,
            color = AppTheme.colors.text,
            textAlign = TextAlign.Center,
        )
        Text(
            text = message,
            style = AppTheme.type.body,
            color = AppTheme.colors.text2,
            textAlign = TextAlign.Center,
        )
    }
}
