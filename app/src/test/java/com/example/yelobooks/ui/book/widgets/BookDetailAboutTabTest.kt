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
class BookDetailAboutTabTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val fullBook = FullBookModel(
        id = "1", title = "Clean Code", authors = "Robert C. Martin",
        description = "A Handbook of Agile Software Craftsmanship.",
        categories = "Computers / Programming",
        isForSale = false
    )

    @Test
    fun showView() {
        composeRule.setContent { BookDetailAboutTab(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.ABOUT_TAB).assertIsDisplayed()
    }

    @Test
    fun showDescription_WhenPresent() {
        composeRule.setContent { BookDetailAboutTab(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.DESCRIPTION).assertIsDisplayed()
    }

    @Test
    fun showDescriptionFallback_WhenDescriptionIsNull() {
        val book = fullBook.copy(description = null)

        composeRule.setContent { BookDetailAboutTab(book = book) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.DESCRIPTION).assertIsDisplayed()
    }

    @Test
    fun showDescriptionFallback_WhenDescriptionIsBlank() {
        val book = fullBook.copy(description = "   ")

        composeRule.setContent { BookDetailAboutTab(book = book) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.DESCRIPTION).assertIsDisplayed()
    }

    @Test
    fun showCategoriesRow_WhenCategoriesAreNotEmpty() {
        composeRule.setContent { BookDetailAboutTab(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.CATEGORIES).assertIsDisplayed()
    }

    @Test
    fun hideCategoriesRow_WhenCategoriesAreEmpty() {
        val book = fullBook.copy(categories = "")

        composeRule.setContent { BookDetailAboutTab(book = book) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.CATEGORIES).assertDoesNotExist()
    }

    @Test
    fun hideCategoriesRow_WhenCategoriesContainOnlyDelimiters() {
        val book = fullBook.copy(categories = " , / ")

        composeRule.setContent { BookDetailAboutTab(book = book) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.CATEGORIES).assertDoesNotExist()
    }
}
