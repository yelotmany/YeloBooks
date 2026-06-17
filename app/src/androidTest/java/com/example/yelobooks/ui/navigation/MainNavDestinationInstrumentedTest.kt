package com.example.yelobooks.ui.navigation

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.HiltTestActivity
import com.example.yelobooks.ui.navigation.utils.MainNavigationTestTags
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Created by Youssef El Otmany on 08/06/2026.
 */

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MainNavDestinationInstrumentedTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<HiltTestActivity>()

    private lateinit var navigationController: TestNavHostController

    @Before
    fun setUpNavigationGraph() {
        composeRule.setContent {
            navigationController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }

            YeloBooksUi(navController = navigationController)
        }
    }

    @Test
    fun clickBackAfterNavigate_shouldReturnToPreviousTab() {

        composeRule.onNodeWithTag(MainNavigationTestTags.searchTab).performClick()

        var current = navigationController.currentBackStackEntry?.destination
        assertTrue(
            "Assert current Route as SearchRoute",
            current?.hasRoute(SearchRoute::class) == true
        )

        //pop
        composeRule.runOnUiThread { navigationController.popBackStack() }
        composeRule.waitForIdle()

        current = navigationController.currentBackStackEntry?.destination
        assertTrue(
            "Assert current Screen Home after pop",
            current?.hasRoute(HomeRoute::class) == true
        )
    }

    @Test
    fun clickBackAfterNavigateTwice_shouldReturnToHomeTab() {

        // The stack will have [Home, Search]
        composeRule.onNodeWithTag(MainNavigationTestTags.searchTab).performClick()
        // The stack will have [Home, Profile]
        composeRule.onNodeWithTag(MainNavigationTestTags.profileTab).performClick()

        var current = navigationController.currentBackStackEntry?.destination

        assertTrue(
            "Assert current route is ProfileRoute",
            current?.hasRoute(ProfileRoute::class) == true
        )

        // pop
        composeRule.runOnUiThread { navigationController.popBackStack() }
        composeRule.waitForIdle()

        current = navigationController.currentBackStackEntry?.destination
        assertTrue(
            "Assert current route is HomeRoute",
            current?.hasRoute(HomeRoute::class) == true
        )
    }
}