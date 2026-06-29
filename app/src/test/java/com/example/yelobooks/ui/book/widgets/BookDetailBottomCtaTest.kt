package com.example.yelobooks.ui.book.widgets

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class BookDetailBottomCtaTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showView() {
        composeRule.setContent {
            BookDetailBottomCta(
                isForSale = false,
                buyLink = null,
                onBuyClicked = {},
                onSaveClicked = {}
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.BOTTOM_CTA).assertIsDisplayed()
    }

    @Test
    fun showSaveButton_Always() {
        composeRule.setContent {
            BookDetailBottomCta(
                isForSale = false,
                buyLink = null,
                onBuyClicked = {},
                onSaveClicked = {}
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.SAVE_BUTTON).assertIsDisplayed()
    }

    @Test
    fun showBuyButton_WhenForSaleAndBuyLinkIsPresent() {
        composeRule.setContent {
            BookDetailBottomCta(
                isForSale = true,
                buyLink = "https://play.google.com/store/books",
                onBuyClicked = {},
                onSaveClicked = {}
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.BUY_BUTTON).assertIsDisplayed()
    }

    @Test
    fun hideBuyButton_WhenNotForSale() {
        composeRule.setContent {
            BookDetailBottomCta(
                isForSale = false,
                buyLink = "https://play.google.com/store/books",
                onBuyClicked = {},
                onSaveClicked = {}
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.BUY_BUTTON).assertDoesNotExist()
    }

    @Test
    fun hideBuyButton_WhenBuyLinkIsNull() {
        composeRule.setContent {
            BookDetailBottomCta(
                isForSale = true,
                buyLink = null,
                onBuyClicked = {},
                onSaveClicked = {}
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.BUY_BUTTON).assertDoesNotExist()
    }

    @Test
    fun saveButtonFiresCallback() {
        var count = 0

        composeRule.setContent {
            BookDetailBottomCta(
                isForSale = false,
                buyLink = null,
                onBuyClicked = {},
                onSaveClicked = { count++ }
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.SAVE_BUTTON).performClick()

        assertEquals(1, count)
    }

    @Test
    fun buyButtonFiresCallback() {
        var count = 0

        composeRule.setContent {
            BookDetailBottomCta(
                isForSale = true,
                buyLink = "https://play.google.com/store/books",
                onBuyClicked = { count++ },
                onSaveClicked = {}
            )
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.BUY_BUTTON).performClick()

        assertEquals(1, count)
    }
}
