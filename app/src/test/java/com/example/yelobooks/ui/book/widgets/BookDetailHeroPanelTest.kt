package com.example.yelobooks.ui.book.widgets

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookDetailHeroPanelTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showView() {
        composeRule.setContent {
            BookDetailHeroPanel(bookId = "", thumbnailUrl = "https://example.com/cover.jpg")
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.HERO_PANEL).assertIsDisplayed()
    }

    @Test
    fun showCoverImage() {
        composeRule.setContent {
            BookDetailHeroPanel(bookId = "", thumbnailUrl = "https://example.com/cover.jpg")
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.COVER_IMAGE).assertIsDisplayed()
    }

    @Test
    fun showCoverImage_WhenThumbnailIsNull() {
        composeRule.setContent {
            BookDetailHeroPanel(bookId = "", thumbnailUrl = null)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.COVER_IMAGE).assertIsDisplayed()
    }
}
