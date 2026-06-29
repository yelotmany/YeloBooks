package com.example.yelobooks.ui.book.view

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.R
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookDetailBodyTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val context = ApplicationProvider.getApplicationContext<Context>()

    private val book = FullBookModel(
        id = "book-1",
        title = "The Pragmatic Programmer",
        authors = "Andrew Hunt, David Thomas",
        description = "A classic on software craftsmanship.",
        categories = "Computers",
        language = "en",
        isForSale = true,
    )

    @Test
    fun showAboutTab_ByDefault() {
        composeRule.setContent { BookDetailBody(book = book, hero = {}) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.ABOUT_TAB).assertIsDisplayed()
        composeRule.onNodeWithTag(BookDetailScreenTestTags.DETAILS_TAB).assertDoesNotExist()
    }

    @Test
    fun switchToDetailsTab_WhenDetailsClicked() {
        composeRule.setContent { BookDetailBody(book = book, hero = {}) }

        composeRule.onNodeWithText(context.getString(R.string.tab_details)).performClick()

        composeRule.onNodeWithTag(BookDetailScreenTestTags.DETAILS_TAB).assertIsDisplayed()
        composeRule.onNodeWithTag(BookDetailScreenTestTags.ABOUT_TAB).assertDoesNotExist()
    }

    @Test
    fun switchBackToAboutTab_WhenAboutClicked() {
        composeRule.setContent { BookDetailBody(book = book, hero = {}) }

        composeRule.onNodeWithText(context.getString(R.string.tab_details)).performClick()
        composeRule.onNodeWithText(context.getString(R.string.tab_about)).performClick()

        composeRule.onNodeWithTag(BookDetailScreenTestTags.ABOUT_TAB).assertIsDisplayed()
        composeRule.onNodeWithTag(BookDetailScreenTestTags.DETAILS_TAB).assertDoesNotExist()
    }
}
