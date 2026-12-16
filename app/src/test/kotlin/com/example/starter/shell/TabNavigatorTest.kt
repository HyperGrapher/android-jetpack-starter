package com.example.starter.shell

import androidx.compose.runtime.mutableIntStateOf
import androidx.navigation3.runtime.NavKey
import com.example.starter.core.model.nav.HomeKey
import com.example.starter.core.model.nav.SearchKey
import com.example.starter.core.model.nav.TopLevelKeys
import kotlinx.serialization.Serializable
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TabNavigatorTest {
    @Serializable
    private data class Detail(
        val id: Int,
    ) : NavKey

    private fun navigator() =
        TabNavigator(
            tabs = TopLevelKeys,
            stacks = TopLevelKeys.map { mutableListOf(it) },
            currentIndex = mutableIntStateOf(0),
        )

    @Test
    fun startsOnHomeAndBackIsNotHandled() {
        val nav = navigator()
        assertEquals(listOf<NavKey>(HomeKey), nav.currentStack)
        assertFalse(nav.canHandleBack)
        assertFalse(nav.back())
    }

    @Test
    fun backFromAnotherTabRootGoesToHome() {
        val nav = navigator()
        nav.select(1)
        assertEquals(listOf<NavKey>(SearchKey), nav.currentStack)
        assertTrue(nav.canHandleBack)
        assertTrue(nav.back())
        assertEquals(0, nav.selectedIndex)
        assertFalse(nav.back())
    }

    @Test
    fun selectingTheActiveTabPopsToItsRoot() {
        val nav = navigator()
        nav.push(Detail(1))
        nav.push(Detail(2))
        nav.select(0)
        assertEquals(listOf<NavKey>(HomeKey), nav.currentStack)
    }

    @Test
    fun tabsKeepTheirStackWhenSwitching() {
        val nav = navigator()
        nav.select(1)
        nav.push(Detail(7))
        nav.select(0)
        nav.select(1)
        assertEquals(listOf(SearchKey, Detail(7)), nav.currentStack)
    }

    @Test
    fun backPopsDetailBeforeLeavingTheTab() {
        val nav = navigator()
        nav.select(2)
        nav.push(Detail(1))
        assertTrue(nav.back())
        assertEquals(2, nav.selectedIndex)
        assertTrue(nav.back())
        assertEquals(0, nav.selectedIndex)
    }
}
