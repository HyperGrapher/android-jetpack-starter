package com.example.starter.core.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Immutable
data class AppTabItem(
    val icon: ImageVector,
    val label: String,
)

object AppTabBarDefaults {
    val Height: Dp = 68.dp
    val SideInset: Dp = 12.dp
    val BottomOffset: Dp = 18.dp
    internal val MinLabelSize = 8.sp
    private val Radius: Dp = 26.dp
    private val IconSize: Dp = 22.dp
    private val IndicatorWidth: Dp = 44.dp
    private val IndicatorHeight: Dp = 28.dp
    private val ContentGap: Dp = 16.dp

    internal val Shape = RoundedCornerShape(Radius)
    internal val Icon = IconSize
    internal val Indicator = IndicatorWidth to IndicatorHeight

    /** Bottom padding every tab screen adds so content can scroll clear of the floating bar. */
    val contentBottomPadding: Dp
        @Composable
        get() =
            Height + BottomOffset + ContentGap +
                WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
}

/**
 * Floating bottom navigation bar. Screen content can scroll behind it while reserving bottom space.
 */
@Composable
fun AppTabBar(
    items: List<AppTabItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = AppTheme.colors
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding())
                .padding(horizontal = AppTabBarDefaults.SideInset)
                .padding(bottom = AppTabBarDefaults.BottomOffset),
    ) {
        Surface(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(AppTabBarDefaults.Height)
                    .shadow(elevation = 24.dp, shape = AppTabBarDefaults.Shape, clip = false),
            shape = AppTabBarDefaults.Shape,
            color = colors.surface.copy(alpha = 0.86f),
            border = BorderStroke(1.dp, colors.line2),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                items.forEachIndexed { index, item ->
                    TabButton(
                        item = item,
                        selected = index == selectedIndex,
                        onClick = { onSelect(index) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun TabButton(
    item: AppTabItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = AppTheme.colors
    Column(
        modifier =
            modifier
                .height(AppTabBarDefaults.Height)
                .selectable(selected = selected, role = Role.Tab, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        val (indicatorWidth, indicatorHeight) = AppTabBarDefaults.Indicator
        Box(
            modifier =
                Modifier
                    .size(indicatorWidth, indicatorHeight)
                    .background(
                        if (selected) colors.roseSoft else Color.Transparent,
                        RoundedCornerShape(indicatorHeight / 2),
                    ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = null,
                modifier = Modifier.size(AppTabBarDefaults.Icon),
                tint = if (selected) colors.roseIcon else colors.text3,
            )
        }
        // Long translated labels shrink to fit one line instead of being cut off.
        BasicText(
            text = item.label,
            modifier = Modifier.padding(top = 2.dp, start = 2.dp, end = 2.dp),
            style =
                AppTheme.type.tabLabel.copy(
                    color = if (selected) colors.text else colors.text3,
                    textAlign = TextAlign.Center,
                ),
            maxLines = 1,
            autoSize =
                TextAutoSize.StepBased(
                    minFontSize = AppTabBarDefaults.MinLabelSize,
                    maxFontSize = AppTheme.type.tabLabel.fontSize,
                    stepSize = 0.25.sp,
                ),
        )
    }
}
