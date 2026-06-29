package com.example.yelobooks.ui.book.widgets

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import com.example.yelobooks.ui.utils.IconImageKey
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookDetailRatingRowTest {

    @get:Rule
    val composeRule = createComposeRule()


    /**
     * Test the view is visible
     */
    @Test
    fun showView() {

        val rating = 1.0
        val totalOfReviews = 200

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()

        for (i in 0..4) {
            composeRule.onNodeWithTag(BookDetailScreenTestTags.ratingViewStart(i))
                .assertIsDisplayed()
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW_VALUE).assertIsDisplayed()
    }

    @Test
    fun showFilledStarsWhenIsExact() {

        val rating = 2.0
        val totalOfReviews = 200

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()

        val expected = listOf(
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.StarBorder,
            Icons.Default.StarBorder,
            Icons.Default.StarBorder,
        )

        expected.forEachIndexed { index, vector ->
            composeRule.onNodeWithTag(
                BookDetailScreenTestTags.ratingViewStart(index),
                useUnmergedTree = true,
            ).assert(SemanticsMatcher.expectValue(IconImageKey, vector))
        }
    }

    @Test
    fun showHalfStar_WhenRemainderIsExact() {

        val rating = 4.5
        val totalOfReviews = 200

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()

        val expected = listOf(
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.AutoMirrored.Filled.StarHalf,
        )

        expected.forEachIndexed { index, vector ->
            composeRule.onNodeWithTag(
                BookDetailScreenTestTags.ratingViewStart(index),
                useUnmergedTree = true,
            ).assert(SemanticsMatcher.expectValue(IconImageKey, vector))
        }
    }

    @Test
    fun showHalfStar_WhenRemainderInRange_HigherCase() {

        val rating = 3.7
        val totalOfReviews = 300

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()

        val expected = listOf(
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.AutoMirrored.Filled.StarHalf,
            Icons.Default.StarBorder,
        )

        expected.forEachIndexed { index, vector ->
            composeRule.onNodeWithTag(
                BookDetailScreenTestTags.ratingViewStart(index),
                useUnmergedTree = true,
            ).assert(SemanticsMatcher.expectValue(IconImageKey, vector))
        }
    }

    @Test
    fun showHalfStar_WhenRemainderInRange_LowerCase() {

        val rating = 3.2
        val totalOfReviews = 300

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()

        val expected = listOf(
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.AutoMirrored.Filled.StarHalf,
            Icons.Default.StarBorder,
        )

        expected.forEachIndexed { index, vector ->
            composeRule.onNodeWithTag(
                BookDetailScreenTestTags.ratingViewStart(index),
                useUnmergedTree = true,
            ).assert(SemanticsMatcher.expectValue(IconImageKey, vector))
        }
    }

    @Test
    fun showCompleteStartWhenRemainderItAlmost() {

        val rating = 3.8
        val totalOfReviews = 240

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()

        val expected = listOf(
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.StarBorder,
        )

        expected.forEachIndexed { index, vector ->
            composeRule.onNodeWithTag(
                BookDetailScreenTestTags.ratingViewStart(index),
                useUnmergedTree = true,
            ).assert(SemanticsMatcher.expectValue(IconImageKey, vector))
        }
    }

    @Test
    fun abortSmallRemainderWhenIsSmall() {

        val rating = 4.19
        val totalOfReviews = 4553

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW).assertIsDisplayed()

        val expected = listOf(
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.Star,
            Icons.Default.StarBorder,
        )

        expected.forEachIndexed { index, vector ->
            composeRule.onNodeWithTag(
                BookDetailScreenTestTags.ratingViewStart(index),
                useUnmergedTree = true,
            ).assert(SemanticsMatcher.expectValue(IconImageKey, vector))
        }
    }

    /**
     * Test the view is visible
     */
    @Test
    fun showTotalOfReviews() {

        val rating = 2.0
        val totalOfReviews = 200

        composeRule.setContent {
            BookDetailRatingRow(rating = rating, count = totalOfReviews)
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.RATING_VIEW_VALUE).assertIsDisplayed()
    }

}