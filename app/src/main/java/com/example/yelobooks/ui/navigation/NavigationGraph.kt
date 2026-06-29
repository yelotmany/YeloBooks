@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.yelobooks.ui.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.yelobooks.ui.book.view.BookDetailScreen
import com.example.yelobooks.ui.browse.view.BrowseScreen
import com.example.yelobooks.ui.home.view.HomeScreen
import com.example.yelobooks.ui.library.view.LibraryScreen
import com.example.yelobooks.ui.profile.view.ProfileScreen
import com.example.yelobooks.ui.search.view.SearchScreen

/**
 * Created by Youssef El Otmany on 02/06/2026.
 */

@Composable
fun YeloBooksUi(
    navController: NavHostController = rememberNavController()
) {

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination


    NavigationSuiteScaffold(
        navigationSuiteItems = {
            MainNavDestination.entries.forEach {
                item(
                    modifier = Modifier.testTag(it.testTag),
                    selected = currentDestination?.hasRoute(it.route::class) == true,
                    onClick = {
                        navController.navigate(it.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            // Avoid duplication after double tab
                            launchSingleTop = true
                            // Restore previous saved state
                            restoreState = true
                        }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(it.icon),
                            contentDescription = stringResource(it.contentDescription),
                            Modifier.size(24.dp)
                        )
                    },
                    label = { Text(stringResource(it.label)) }
                )
            }
        }
    ) {
        AppNavHost(
            navController = navController,
            startDestination = MainNavDestination.Home
        )
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: MainNavDestination
) {
    SharedTransitionLayout {
        val sharedTransitionScope = this

        NavHost(
            navController = navController,
            startDestination = startDestination.route
        ) {

            composable<HomeRoute> {
                HomeScreen(
                    sharedTransitionScope = sharedTransitionScope,
                    animatedVisibilityScope = this,
                    onCardClick = { bookId, thumbnailUrl ->
                        navController.navigate(BookDetailRoute(bookId, thumbnailUrl))
                    }
                )
            }

            composable<SearchRoute> {
                SearchScreen()
            }

            composable<BrowseRoute> {
                BrowseScreen()
            }

            composable<LibraryRoute> {
                LibraryScreen()
            }

            composable<ProfileRoute> {
                ProfileScreen()
            }

            composable<BookDetailRoute> {
                BookDetailScreen(
                    sharedTransitionScope = sharedTransitionScope,
                    animatedVisibilityScope = this,
                    onBackClicked = { navController.navigateUp() }
                )
            }
        }
    }
}
