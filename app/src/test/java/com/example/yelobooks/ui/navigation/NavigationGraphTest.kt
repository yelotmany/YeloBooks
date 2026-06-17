package com.example.yelobooks.ui.navigation

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.HiltTestActivity
import com.example.yelobooks.ui.browse.utils.BrowseScreenTestTags
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags
import com.example.yelobooks.ui.library.utils.LibraryScreenTestTags
import com.example.yelobooks.ui.navigation.utils.MainNavigationTestTags
import com.example.yelobooks.ui.profile.utils.ProfileScreenTestTags
import com.example.yelobooks.ui.search.utils.SearchScreenTestTags
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
@Config(application = HiltTestApplication::class)
class NavigationGraphTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<HiltTestActivity>()

    private lateinit var navController: TestNavHostController

    @Before
    fun createNavController() {
        hiltRule.inject()
        composeRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }

            YeloBooksUi(navController = navController)
        }
    }

    @Test
    fun firstRouteShouldBeHomeRoot() {

        val current = navController.currentBackStackEntry?.destination
        assertTrue(current?.hasRoute(HomeRoute::class) == true)

        composeRule.onNodeWithTag(HomeScreenTestTags.SCREEN).assertIsDisplayed()
    }

    @Test
    fun navigateToSearchRouteShouldShowSearchScreen() {

        //Navigate to Search route
        composeRule.runOnUiThread { navController.navigate(SearchRoute) }

        val current = navController.currentBackStackEntry?.destination

        assertTrue(current?.hasRoute(SearchRoute::class) == true)

        composeRule.onNodeWithTag(SearchScreenTestTags.screen).assertIsDisplayed()
    }

    @Test
    fun navigateToLibraryRouteShouldShowLibrary() {

        composeRule.runOnUiThread { navController.navigate(LibraryRoute) }

        val current = navController.currentBackStackEntry?.destination
        assertTrue(current?.hasRoute(LibraryRoute::class) == true)

        composeRule.onNodeWithTag(LibraryScreenTestTags.screen).assertIsDisplayed()
    }

    @Test
    fun navigateToProfileRouteShouldShowProfile() {

        composeRule.runOnUiThread { navController.navigate(ProfileRoute) }

        val current = navController.currentBackStackEntry?.destination
        assertTrue(current?.hasRoute(ProfileRoute::class) == true)

        composeRule.onNodeWithTag(ProfileScreenTestTags.screen).assertIsDisplayed()
    }

    @Test
    fun tappingSearchTab_shouldShowSearchScreen() {
        composeRule.onNodeWithTag(MainNavigationTestTags.searchTab).performClick()
        composeRule.onNodeWithTag(SearchScreenTestTags.screen).assertIsDisplayed()
    }

    @Test
    fun tappingBrowseTab_shouldShowBrowseScreen() {
        composeRule.onNodeWithTag(MainNavigationTestTags.browseTab).performClick()
        composeRule.onNodeWithTag(BrowseScreenTestTags.screen).isDisplayed()
    }

    @Test
    fun tappingLibraryTab_shouldShowSearchScreen() {
        composeRule.onNodeWithTag(MainNavigationTestTags.searchTab).performClick()
        composeRule.onNodeWithTag(SearchScreenTestTags.screen).isDisplayed()
    }

    @Test
    fun tappingProfileTab_shouldShowSearchScreen() {
        composeRule.onNodeWithTag(MainNavigationTestTags.profileTab).performClick()
        composeRule.onNodeWithTag(ProfileScreenTestTags.screen).isDisplayed()
    }

    @Test
    fun popBackStackFromSearchTab_shouldShowHomeScreen() {

        composeRule.onNodeWithTag(MainNavigationTestTags.searchTab).performClick()
        var current = navController.currentBackStackEntry?.destination
        assertTrue((current?.hasRoute(SearchRoute::class) == true))
        navController.popBackStack()

        current = navController.currentBackStackEntry?.destination
        assertFalse(current?.hasRoute(SearchRoute::class) == true)
        assertTrue(current?.hasRoute(HomeRoute::class) == true)
        composeRule.onNodeWithTag(HomeScreenTestTags.SCREEN).assertIsDisplayed()
    }

    @Test
    fun clickBackAfterNavigate_shouldReturnToHomeScreen() {

        composeRule.onNodeWithTag(MainNavigationTestTags.searchTab).performClick()

        var current = navController.currentBackStackEntry?.destination
        assertTrue(
            "Assert current Route as SearchRoute",
            current?.hasRoute(SearchRoute::class) == true
        )

        //pop
        composeRule.runOnUiThread { navController.popBackStack() }
        composeRule.waitForIdle()

        current = navController.currentBackStackEntry?.destination
        assertTrue(
            "Assert current Screen Home after pop",
            current?.hasRoute(HomeRoute::class) == true
        )
    }

}