package com.example.yelobooks.ui.home.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.data.book.database.model.AccessStatus
import com.example.yelobooks.domain.book.model.BookModel
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags
import com.example.yelobooks.ui.home.widgets.HomeScreenCard
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 17/06/2026.
 */
@RunWith(AndroidJUnit4::class)
class HomeScreenCardTest {

    @get:Rule
    val composeRule = createComposeRule()

    val bookModel = BookModel(
        "XdMBTKWSfeMC",
        "Taras Bulba",
        "Nikolái V. Gogol",
        "http://books.google.com/books/content?id=5wBQEp6ruIAC&printsec=frontcover&img=1&zoom=5&edge=curl&source=gbs_api",
        null,
        "2006-12-19",
        AccessStatus.SAMPLE
    )

    @Test
    fun homeScreenCard_ShowsTheRightElementsTest() {

        composeRule.setContent {
            Box(Modifier.width(140.dp)) {
                HomeScreenCard(
                    book = bookModel,
                    onClick = { _, _ -> })
            }
        }

        //useUnmergedTree required because clickable and toggleable modifiers merges their descendants.
        composeRule.onNodeWithTag(HomeScreenTestTags.CARD_IMAGE, useUnmergedTree = true)
            .assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.CARD_TITLE, useUnmergedTree = true)
            .assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.CARD_AUTHOR, useUnmergedTree = true)
            .assertIsDisplayed()
    }

    @Test
    fun homeScreenCard_ShowsTheRightElementsTestWhenLarge() {

        composeRule.setContent {
            Box(Modifier.width(280.dp)) {
                HomeScreenCard(
                    book = bookModel,
                    onClick = { _, _ -> })
            }
        }

        //useUnmergedTree required because clickable and toggleable modifiers merges their descendants.
        composeRule.onNodeWithTag(HomeScreenTestTags.CARD_IMAGE, useUnmergedTree = true)
            .assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.CARD_TITLE, useUnmergedTree = true)
            .assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.CARD_AUTHOR, useUnmergedTree = true)
            .assertIsDisplayed()
    }

    @Test
    fun homeScreenCard_PerformsClickTest() {

        var count = 0
        val onClick: () -> Unit = { count++ }
        composeRule.setContent {
            HomeScreenCard(
                book = bookModel,
                onClick = { _, _ -> onClick() })
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.CARD).performClick()

        assertEquals(count, 1)


    }

}