package com.example.yelobooks.ui.book.widgets

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookDetailCategoriesRowTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showView() {
        composeRule.setContent {
            BookDetailCategoriesRow(categoryList = listOf("Fiction"))
        }

        composeRule.onNodeWithTag(BookDetailScreenTestTags.CATEGORIES).assertIsDisplayed()
    }

    @Test
    fun showChipsForEachUniqueCategory() {
        val categories = listOf("Fiction", "Drama", "Mystery")

        composeRule.setContent {
            BookDetailCategoriesRow(categoryList = categories)
        }

        categories.forEach { category ->
            composeRule.onNodeWithText(category).assertIsDisplayed()
        }
    }

    @Test
    fun showDuplicateCategoryOnce() {
        val categories = listOf("Fiction", "Fiction", "Drama")

        composeRule.setContent {
            BookDetailCategoriesRow(categoryList = categories)
        }

        composeRule.onNodeWithText("Fiction").assertIsDisplayed()
        composeRule.onNodeWithText("Drama").assertIsDisplayed()
    }
}
