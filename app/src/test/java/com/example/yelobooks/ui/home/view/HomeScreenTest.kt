package com.example.yelobooks.ui.home.view

import androidx.compose.runtime.remember
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.domain.book.model.BookModel
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.flow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Created by Youssef El Otmany on 16/06/2026.
 */
@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun refreshLoading_ShowsProgressAndHidesOtherViews() {
        composeRule.setContent {
            // a flow that never emits keeps the paged REFRESH state at Loading
            val items = remember { flow<PagingData<BookModel>> { awaitCancellation() } }
                .collectAsLazyPagingItems()
            HomeScreen(books = items, onCardClick = { _, _ -> })
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.PROGRESS_BAR).assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.SCREEN_CONTENT).assertIsNotDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.ERROR).assertIsNotDisplayed()
    }
}
