@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.yelobooks.ui.home.view

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemContentType
import androidx.paging.compose.itemKey
import com.example.yelobooks.R
import com.example.yelobooks.domain.book.model.BookModel
import com.example.yelobooks.ui.home.preview.HomeScreenPreviewDataProvider
import com.example.yelobooks.ui.home.uistate.HomeUiState
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags
import com.example.yelobooks.ui.home.viewmodel.HomeScreenViewModel
import com.example.yelobooks.ui.home.widgets.HomeScreenCard
import com.example.yelobooks.ui.home.widgets.YeloSearchBar
import kotlinx.coroutines.flow.flowOf
import java.io.IOException

/**
 * Created by Youssef El Otmany on 02/06/2026.
 */

@Composable
fun HomeScreen(
    viewModel: HomeScreenViewModel = hiltViewModel(),
    onCardClick: (bookId: String, thumbnailUrl: String?) -> Unit,
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
) {
    val books = viewModel.books.collectAsLazyPagingItems()
    HomeScreen(
        books = books,
        onCardClick = onCardClick,
        sharedTransitionScope = sharedTransitionScope,
        animatedVisibilityScope = animatedVisibilityScope
    )
}

@Composable
internal fun formatErrorText(error: Throwable): String {
    return if (error is IOException) stringResource(R.string.network_error)
    else stringResource(R.string.generic_error_message)
}

@Composable
internal fun HomeScreen(
    books: LazyPagingItems<BookModel>,
    onCardClick: (bookId: String, thumbnailUrl: String?) -> Unit,
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
) {
    val uiState = HomeUiState.from(books.loadState, books.itemCount)

    Box(
        Modifier
            .testTag(HomeScreenTestTags.SCREEN)
            .fillMaxSize()
    ) {
        when (uiState) {
            is HomeUiState.Loading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(Modifier.testTag(HomeScreenTestTags.PROGRESS_BAR))
            }

            is HomeUiState.Error -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag(HomeScreenTestTags.ERROR)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(formatErrorText(uiState.error), textAlign = TextAlign.Center)
            }

            is HomeUiState.Empty, is HomeUiState.Content ->
                HomeScreenContent(
                    modifier = Modifier.testTag(HomeScreenTestTags.SCREEN_CONTENT),
                    books = books,
                    onCardClick = onCardClick,
                    sharedTransitionScope = sharedTransitionScope,
                    animatedVisibilityScope = animatedVisibilityScope
                )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeScreenContent(
    modifier: Modifier = Modifier,
    books: LazyPagingItems<BookModel>,
    onCardClick: (bookId: String, thumbnailUrl: String?) -> Unit,
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
) {

    Scaffold(
        modifier = modifier,
        topBar = { YeloSearchBar() }
    ) { innerPadding ->

        if (books.itemCount == 0) {
            Box(
                Modifier
                    .fillMaxSize()
                    .testTag(HomeScreenTestTags.EMPTY_LIST_VIEW),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.home_screen_empty_list))
            }
        } else {
            LazyVerticalGrid(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .testTag(HomeScreenTestTags.LIST_WITH_BOOKS),
                columns = GridCells.Adaptive(minSize = 140.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 8.dp, horizontal = 16.dp)
            ) {
                items(
                    count = books.itemCount,
                    key = books.itemKey { it.id },
                    contentType = books.itemContentType { "book" },
                ) { index ->
                    books[index]?.let {
                        HomeScreenCard(
                            book = it,
                            onClick = onCardClick,
                            sharedTransitionScope = sharedTransitionScope,
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                    }
                }

                when (val append = books.loadState.append) {
                    is LoadState.Loading -> item(span = { GridItemSpan(maxLineSpan) }) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .testTag(HomeScreenTestTags.APPEND_PROGRESS_BAR),
                            contentAlignment = Alignment.Center,
                        ) { CircularProgressIndicator() }
                    }

                    is LoadState.Error -> item(span = { GridItemSpan(maxLineSpan) }) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .testTag(HomeScreenTestTags.APPEND_ERROR),
                            contentAlignment = Alignment.Center,
                        ) {
                            TextButton(onClick = { books.retry() }) {
                                Text(formatErrorText(append.error))
                            }
                        }
                    }

                    else -> Unit
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenSuccessPreview(
    @PreviewParameter(provider = HomeScreenPreviewDataProvider::class)
    books: List<BookModel>
) {
    val items = flowOf(PagingData.from(books)).collectAsLazyPagingItems()
    HomeScreen(books = items, onCardClick = { _, _ -> })
}
