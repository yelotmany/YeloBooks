package com.example.yelobooks.ui.book.view

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.uistate.BookDetailUiState
import com.example.yelobooks.ui.book.utils.BookDetailPreviewDataProvider
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags as Tags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertTrue

/**
 * Single instrumented test for the whole BookDetail screen. It folds the per-widget UI tests into
 * a few large scenarios (instrumented runs are costly) and locates everything by testTag.
 */
@RunWith(AndroidJUnit4::class)
class BookDetailViewTest {

    @get:Rule
    val composeRule = createComposeRule()

    /** Rich model with every optional field populated and isForSale + buyLink set. */
    private val fullBook: FullBookModel = BookDetailPreviewDataProvider().values.first()

    /** Bare model: only required fields, not for sale, unknown language code. */
    private val minimalBook = FullBookModel(
        id = "min-1",
        title = "Minimal Book",
        authors = "Anonymous",
        categories = "",
        isForSale = false,
        language = "ru",
    )

    /** Scrolls the Success body to the node carrying [tag] so it can be asserted/clicked. */
    private fun scrollTo(tag: String) {
        composeRule.onNodeWithTag(Tags.SCREEN).performScrollToNode(hasTestTag(tag))
    }

    @Test
    fun successFullBook_showsAllContent_andInteractionsWork() {
        var backClicked = false
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Success(fullBook),
                thumbnailUrl = fullBook.thumbnailUrl,
                onBackClicked = { backClicked = true },
            )
        }

        // Top bar (fixed) + hero are visible immediately.
        composeRule.onNodeWithTag(Tags.HERO_PANEL).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.BACK_BUTTON).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.BOOKMARK_BUTTON).assertIsDisplayed()

        // Title block.
        listOf(Tags.TITLE, Tags.SUBTITLE, Tags.AUTHORS, Tags.RATING_VIEW).forEach {
            scrollTo(it)
            composeRule.onNodeWithTag(it).assertIsDisplayed()
        }

        // About tab content (default selection).
        scrollTo(Tags.ABOUT_TAB)
        composeRule.onNodeWithTag(Tags.ABOUT_TAB).assertIsDisplayed()
        scrollTo(Tags.DESCRIPTION)
        composeRule.onNodeWithTag(Tags.DESCRIPTION).assertIsDisplayed()
        scrollTo(Tags.CATEGORIES)
        composeRule.onNodeWithTag(Tags.CATEGORIES).assertIsDisplayed()

        // Bottom CTA — buy shown because isForSale && buyLink != null.
        scrollTo(Tags.BUY_BUTTON)
        composeRule.onNodeWithTag(Tags.BUY_BUTTON).assertIsDisplayed()
        scrollTo(Tags.SAVE_BUTTON)
        composeRule.onNodeWithTag(Tags.SAVE_BUTTON).assertIsDisplayed()

        // Switch to the Details tab — every meta row is present for the full model.
        scrollTo(Tags.TAB_DETAILS)
        composeRule.onNodeWithTag(Tags.TAB_DETAILS).performClick()
        composeRule.onNodeWithTag(Tags.ABOUT_TAB).assertDoesNotExist()
        listOf(
            Tags.DETAILS_TAB,
            Tags.DETAILS_AUTHOR,
            Tags.DETAILS_PUBLISHER,
            Tags.DETAILS_PUBLISHED_DATE,
            Tags.DETAILS_PAGES,
            Tags.DETAILS_LANGUAGE,
            Tags.DETAILS_ISBN,
            Tags.DETAILS_AVAILABILITY,
        ).forEach {
            scrollTo(it)
            composeRule.onNodeWithTag(it).assertIsDisplayed()
        }

        // Switch back to About.
        scrollTo(Tags.TAB_ABOUT)
        composeRule.onNodeWithTag(Tags.TAB_ABOUT).performClick()
        scrollTo(Tags.ABOUT_TAB)
        composeRule.onNodeWithTag(Tags.ABOUT_TAB).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.DETAILS_AUTHOR).assertDoesNotExist()

        // Interactions: CTAs + bookmark are clickable (fire a not-implemented toast, no crash).
        scrollTo(Tags.BUY_BUTTON)
        composeRule.onNodeWithTag(Tags.BUY_BUTTON).performClick()
        scrollTo(Tags.SAVE_BUTTON)
        composeRule.onNodeWithTag(Tags.SAVE_BUTTON).performClick()
        composeRule.onNodeWithTag(Tags.BOOKMARK_BUTTON).performClick()

        // Back is the one hoisted callback we can assert.
        composeRule.onNodeWithTag(Tags.BACK_BUTTON).performClick()
        assertTrue(backClicked)
    }

    @Test
    fun successMinimalBook_hidesOptionals_andShowsFallbacks() {
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Success(minimalBook),
                thumbnailUrl = null,
                onBackClicked = {},
            )
        }

        // Title block: no subtitle, no rating.
        composeRule.onNodeWithTag(Tags.SUBTITLE).assertDoesNotExist()
        composeRule.onNodeWithTag(Tags.RATING_VIEW).assertDoesNotExist()

        // About tab: description fallback is shown (same tag), categories row hidden.
        scrollTo(Tags.ABOUT_TAB)
        composeRule.onNodeWithTag(Tags.DESCRIPTION).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.CATEGORIES).assertDoesNotExist()

        // Details tab: only author, language (unknown-code fallback) and availability remain.
        scrollTo(Tags.TAB_DETAILS)
        composeRule.onNodeWithTag(Tags.TAB_DETAILS).performClick()
        listOf(Tags.DETAILS_AUTHOR, Tags.DETAILS_LANGUAGE, Tags.DETAILS_AVAILABILITY).forEach {
            scrollTo(it)
            composeRule.onNodeWithTag(it).assertIsDisplayed()
        }
        listOf(
            Tags.DETAILS_PUBLISHER,
            Tags.DETAILS_PUBLISHED_DATE,
            Tags.DETAILS_PAGES,
            Tags.DETAILS_ISBN,
        ).forEach { composeRule.onNodeWithTag(it).assertDoesNotExist() }

        // Bottom CTA: buy hidden (not for sale), save still shown.
        scrollTo(Tags.SAVE_BUTTON)
        composeRule.onNodeWithTag(Tags.SAVE_BUTTON).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.BUY_BUTTON).assertDoesNotExist()
    }

    @Test
    fun loadingState_showsProgressAndHero() {
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Loading(bookId = "book-1"),
                thumbnailUrl = null,
                onBackClicked = {},
            )
        }

        composeRule.onNodeWithTag(Tags.HERO_PANEL).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.PROGRESS_BAR).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.SCREEN).assertDoesNotExist()
    }

    @Test
    fun errorState_showsErrorAndHero() {
        composeRule.setContent {
            BookDetailView(
                uiState = BookDetailUiState.Error,
                thumbnailUrl = null,
                onBackClicked = {},
            )
        }

        composeRule.onNodeWithTag(Tags.HERO_PANEL).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.ERROR_TITLE).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.ERROR_MESSAGE).assertIsDisplayed()
        composeRule.onNodeWithTag(Tags.SCREEN).assertDoesNotExist()
    }
}
