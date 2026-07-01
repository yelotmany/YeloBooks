package com.example.yelobooks.ui.book.widgets

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.R
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookDetailDetailsTabTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val context = ApplicationProvider.getApplicationContext<Context>()

    private val fullBook = FullBookModel(
        id = "1", title = "The Pragmatic Programmer",
        authors = "Andrew Hunt, David Thomas",
        publisher = "Addison-Wesley Professional",
        publishedDate = "1999-10-20",
        pageCount = 352,
        language = "en",
        isbn13 = "9780132119177",
        categories = "Computers",
        isForSale = true
    )

    @Test
    fun showView() {
        composeRule.setContent { BookDetailDetailsTab(book = fullBook) }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.DETAILS_TAB).assertIsDisplayed()
    }

    @Test
    fun showAuthors_Always() {
        composeRule.setContent { BookDetailDetailsTab(book = fullBook) }

        composeRule.onNodeWithText(fullBook.authors).assertIsDisplayed()
    }

    @Test
    fun showPublisher_WhenPresent() {
        composeRule.setContent { BookDetailDetailsTab(book = fullBook) }

        composeRule.onNodeWithText(fullBook.publisher!!).assertIsDisplayed()
    }

    @Test
    fun hidePublisher_WhenNotPresent() {
        val book = fullBook.copy(publisher = null)

        composeRule.setContent { BookDetailDetailsTab(book = book) }

        composeRule.onNodeWithText("Addison-Wesley Professional").assertDoesNotExist()
    }

    @Test
    fun showPublishedDate_WhenPresent() {
        composeRule.setContent { BookDetailDetailsTab(book = fullBook) }

        composeRule.onNodeWithText(fullBook.publishedDate!!).assertIsDisplayed()
    }

    @Test
    fun showPageCount_WhenPresent() {
        composeRule.setContent { BookDetailDetailsTab(book = fullBook) }

        composeRule.onNodeWithText(fullBook.pageCount!!.toString()).assertIsDisplayed()
    }

    @Test
    fun showIsbn_WhenPresent() {
        composeRule.setContent { BookDetailDetailsTab(book = fullBook) }

        composeRule.onNodeWithText(fullBook.isbn13!!).assertIsDisplayed()
    }

    @Test
    fun hidePageCount_WhenZero() {
        val book = fullBook.copy(pageCount = 0)

        composeRule.setContent { BookDetailDetailsTab(book = book) }

        composeRule.onNodeWithText("0").assertDoesNotExist()
    }

    @Test
    fun showAvailability_WhenForSale() {
        val book = fullBook.copy(isForSale = true)

        composeRule.setContent { BookDetailDetailsTab(book = book) }

        composeRule.onNodeWithText(context.getString(R.string.for_sale)).assertIsDisplayed()
    }

    @Test
    fun showAvailability_WhenNotForSale() {
        val book = fullBook.copy(isForSale = false)

        composeRule.setContent { BookDetailDetailsTab(book = book) }

        composeRule.onNodeWithText(context.getString(R.string.not_for_sale)).assertIsDisplayed()
    }

    @Test
    fun showLanguage_WhenKnownCode() {
        val book = fullBook.copy(language = "en")

        composeRule.setContent { BookDetailDetailsTab(book = book) }

        composeRule.onNodeWithText(context.getString(R.string.language_en)).assertIsDisplayed()
    }

    @Test
    fun showLanguage_UppercaseFallback_WhenUnknownCode() {
        val book = fullBook.copy(language = "ru")

        composeRule.setContent { BookDetailDetailsTab(book = book) }

        composeRule.onNodeWithText("RU").assertIsDisplayed()
    }

    @Test
    fun hideLanguage_WhenNull() {
        val book = fullBook.copy(language = null)

        composeRule.setContent { BookDetailDetailsTab(book = book) }

        composeRule.onNodeWithText(context.getString(R.string.language_en)).assertDoesNotExist()
    }
}
