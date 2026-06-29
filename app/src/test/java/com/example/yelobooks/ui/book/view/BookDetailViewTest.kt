package com.example.yelobooks.ui.book.view

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.R
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.uistate.BookDetailUiState
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class BookDetailViewTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val context = ApplicationProvider.getApplicationContext<Context>()

    private val book = FullBookModel(
        id = "book-1",
        title = "The Pragmatic Programmer",
        authors = "Andrew Hunt, David Thomas",
        categories = "Computers",
        isForSale = true,
    )

    @Test
    fun showProgressBarAndHero_WhenLoading() {
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Loading(bookId = "book-1"),
                thumbnailUrl = null,
                onBackClicked = {},
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.PROGRESS_BAR).assertIsDisplayed()
        composeRule.onNodeWithTag(BookDetailScreenTestTags.HERO_PANEL).assertIsDisplayed()
    }

    @Test
    fun showBodyAndHero_WhenSuccess() {
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Success(book),
                thumbnailUrl = null,
                onBackClicked = {},
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.SCREEN).assertIsDisplayed()
        composeRule.onNodeWithTag(BookDetailScreenTestTags.HERO_PANEL).assertIsDisplayed()
    }

    @Test
    fun showErrorMessageAndHero_WhenError() {
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Error,
                thumbnailUrl = null,
                onBackClicked = {},
            )
        }

        composeRule.onNodeWithText(context.getString(R.string.book_detail_screen_error_title))
            .assertIsDisplayed()
        composeRule.onNodeWithText(context.getString(R.string.book_detail_screen_error_message))
            .assertIsDisplayed()
        composeRule.onNodeWithTag(BookDetailScreenTestTags.HERO_PANEL).assertIsDisplayed()
    }

    @Test
    fun backButton_FiresOnBackClicked() {
        var clicked = false
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Success(book),
                thumbnailUrl = null,
                onBackClicked = { clicked = true },
            )
        }

        composeRule.onNodeWithContentDescription(context.getString(R.string.cd_back)).performClick()

        assertTrue(clicked)
    }
}
