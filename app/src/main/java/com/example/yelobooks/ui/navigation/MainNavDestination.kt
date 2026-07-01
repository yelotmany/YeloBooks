package com.example.yelobooks.ui.navigation

import com.example.yelobooks.R
import com.example.yelobooks.ui.navigation.utils.MainNavigationTestTags

enum class MainNavDestination(
    val route: Any,
    val icon: Int,
    val label: Int,
    val contentDescription: Int,
    val testTag: String
) {
    Home(
        HomeRoute,
        icon = R.drawable.ic_home_outlined,
        label = R.string.home,
        contentDescription = R.string.home,
        testTag = MainNavigationTestTags.homeTab
    ),
    Search(
        SearchRoute,
        icon = R.drawable.ic_search_outlined,
        label = R.string.search,
        contentDescription = R.string.search,
        testTag = MainNavigationTestTags.searchTab
    ),
    Browse(
        BrowseRoute,
        icon = R.drawable.ic_category_outlined,
        label = R.string.browse,
        contentDescription = R.string.browse,
        testTag = MainNavigationTestTags.browseTab
    ),
    Library(
        LibraryRoute,
        icon = R.drawable.ic_heart_outlined,
        label = R.string.library,
        contentDescription = R.string.library,
        testTag = MainNavigationTestTags.libraryTab
    ),
    Profile(
        ProfileRoute,
        icon = R.drawable.ic_user_outlined,
        label = R.string.profile,
        contentDescription = R.string.profile,
        testTag = MainNavigationTestTags.profileTab
    )
}
