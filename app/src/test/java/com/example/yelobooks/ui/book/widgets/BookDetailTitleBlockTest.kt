package com.example.yelobooks.ui.book.widgets

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookDetailTitleBlockTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val fullBook = FullBookModel(
        id = "1", title = "The Pragmatic Programmer",
        subtitle = "From Journeyman to Master",
        authors = "Andrew Hunt, David Thomas",
        averageRating = 4.5, ratingsCount = 7,
        categories = "", isForSale = true
    )

    @Test
    fun showView() {
        composeRule.setContent { BookDetailTitleBlock(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.TITLE_BLOCK).assertIsDisplayed()
    }

    @Test
    fun showTitle() {
        composeRule.setContent { BookDetailTitleBlock(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.TITLE).assertIsDisplayed()
    }

    @Test
    fun showAuthors() {
        composeRule.setContent { BookDetailTitleBlock(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.AUTHORS).assertIsDisplayed()
    }

    @Test
    fun showSubtitle_WhenPresent() {
        composeRule.setContent { BookDetailTitleBlock(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.SUBTITLE).assertIsDisplayed()
    }

    @Test
    fun hideSubtitle_WhenNotPresent() {
        val book = fullBook.copy(subtitle = null)

        composeRule.setContent { BookDetailTitleBlock(book = book) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.SUBTITLE).assertDoesNotExist()
    }

    @Test
    fun showRatingRow_WhenRatingIsPresent() {
        composeRule.setContent { BookDetailTitleBlock(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()
    }

    @Test
    fun hideRatingRow_WhenRatingIsNull() {
        val book = fullBook.copy(averageRating = null)

        composeRule.setContent { BookDetailTitleBlock(book = book) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertDoesNotExist()
    }
}
