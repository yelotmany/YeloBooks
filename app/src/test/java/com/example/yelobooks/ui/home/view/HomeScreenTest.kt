package com.example.yelobooks.ui.home.view

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.data.book.database.model.AccessStatus
import com.example.yelobooks.domain.home.book.BookModel
import com.example.yelobooks.ui.home.uistate.HomeUiState
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Created by Youssef El Otmany on 16/06/2026.
 */

val books = listOf(
    BookModel(
        "XdMBTKWSfeMC",
        "Taras Bulba",
        "Nikolái V. Gogol",
        "http://books.google.com/books/content?id=5wBQEp6ruIAC&printsec=frontcover&img=1&zoom=5&edge=curl&source=gbs_api",
        null,
        "2006-12-19",
        AccessStatus.SAMPLE
    ),
    BookModel(
        "icKmd-tlvPMC",
        "Journey to the Center of the Earth",
        "Jules Verne",
        "",
        null,
        "2006-04-25",
        AccessStatus.SAMPLE
    ),
    BookModel(
        "1RKjZlrYouEC",
        "The Dream of the Celt",
        "Mario Vargas Llosa",
        "",
        null,
        "2012-06-05",
        AccessStatus.SAMPLE
    )
)

@RunWith(AndroidJUnit4::class)
class HomeScreenTest{

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun homeScreenState_ShowsLoadingProgressAndHideOtherViews(){

        val uiState = HomeUiState.Loading

        composeRule.setContent {
            HomeScreen(uiState = uiState, onCardClick = {})
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.PROGRESS_BAR).assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.SCREEN_CONTENT).assertIsNotDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.ERROR).assertIsNotDisplayed()
    }

    @Test
    fun homeScreenState_ShowsContentWhenSuccessAndHideOtherViews(){
        val uiState = HomeUiState.Success(books = emptyList())

        composeRule.setContent {
            HomeScreen(uiState = uiState, onCardClick = {})
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.SCREEN_CONTENT).assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.PROGRESS_BAR).assertIsNotDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.ERROR).assertIsNotDisplayed()
    }

    @Test
    fun homeScreenState_ShowsErrorAndHideOtherViews(){
        val uiState = HomeUiState.Error(Throwable(message = "Something went wrong!"))

        composeRule.setContent {
            HomeScreen(uiState = uiState, onCardClick = {})
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.ERROR).assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.PROGRESS_BAR).assertIsNotDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.SCREEN_CONTENT).assertIsNotDisplayed()
    }

    @Test
    fun successState_ShowEmptyState(){

        val uiState = HomeUiState.Success(emptyList())

        composeRule.setContent {
            HomeScreen(uiState = uiState, onCardClick = {})
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.SEARCH_BAR).assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.EMPTY_LIST_VIEW).assertIsDisplayed()
    }

    @Test
    fun successState_ShowBooksList(){

        val uiState = HomeUiState.Success(books)

        composeRule.setContent {
            HomeScreen(uiState = uiState, onCardClick = {})
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.SEARCH_BAR).assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.LIST_WITH_BOOKS).assertIsDisplayed()
    }
}