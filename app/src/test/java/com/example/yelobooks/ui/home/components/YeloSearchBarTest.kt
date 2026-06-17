package com.example.yelobooks.ui.home.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags
import com.example.yelobooks.ui.home.widgets.YeloSearchBar
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Created by Youssef El Otmany on 16/06/2026.
 */

@OptIn(ExperimentalMaterial3Api::class)
@RunWith(AndroidJUnit4::class)
class YeloSearchBarTest {

    @get:Rule
    val composeRule = createComposeRule()


    @Test
    fun searchBar_ShowsSearchIconWhenIsNotSelected() {

        composeRule.setContent {
            YeloSearchBar()
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.SEARCH_BAR_SEARCH_ICON, useUnmergedTree = true)
            .assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.SEARCH_BAR_BACK_BUTTON, useUnmergedTree = true)
            .assertIsNotDisplayed()
    }

    @Test
    fun searchBar_ShowsBackButtonWhenIsSelected() {

        composeRule.setContent {
            YeloSearchBar(
                searchBarState = rememberSearchBarState(
                    initialValue = SearchBarValue.Expanded,
                )
            )
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.SEARCH_BAR_BACK_BUTTON, useUnmergedTree = true)
            .assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.SEARCH_BAR_SEARCH_ICON, useUnmergedTree = true)
            .assertIsNotDisplayed()
    }
}