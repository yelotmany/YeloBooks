package com.example.yelobooks.ui.book.view

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.yelobooks.R
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.uistate.BookDetailUiState
import com.example.yelobooks.ui.book.utils.BookDetailPreviewDataProvider
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import com.example.yelobooks.ui.book.viewmodel.BookDetailViewModel
import com.example.yelobooks.ui.book.widgets.BookDetailAboutTab
import com.example.yelobooks.ui.book.widgets.BookDetailBottomCta
import com.example.yelobooks.ui.book.widgets.BookDetailDetailsTab
import com.example.yelobooks.ui.book.widgets.BookDetailHeroPanel
import com.example.yelobooks.ui.book.widgets.BookDetailTitleBlock

/**
 * Created by Youssef El Otmany on 26/06/2026.
 */

@Composable
fun BookDetailScreen(
    viewModel: BookDetailViewModel = hiltViewModel(),
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
    onBackClicked: () -> Unit
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    val thumbnailUrl = viewModel.thumbnailUrl
    BookDetailView(
        uiState = uiState.value,
        thumbnailUrl = thumbnailUrl,
        sharedTransitionScope = sharedTransitionScope,
        animatedVisibilityScope = animatedVisibilityScope,
        onBackClicked = onBackClicked
    )
}

@Composable
fun BookDetailView(
    uiState: BookDetailUiState,
    thumbnailUrl: String?,
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
    onBackClicked: () -> Unit,
) {
    val context = LocalContext.current
    val notImplementedMessage = stringResource(R.string.not_implemented_yet)
    val showNotImplementedToast =
        { Toast.makeText(context, notImplementedMessage, Toast.LENGTH_SHORT).show() }



    Scaffold(
        topBar = { TopBar(onBackClicked, showNotImplementedToast) }
    ) { innerPadding ->

        val hero = @Composable {
            BookDetailHeroPanel(
                thumbnailUrl = thumbnailUrl,
                bookId = uiState.bookId,
                sharedTransitionScope = sharedTransitionScope,
                animatedVisibilityScope = animatedVisibilityScope
            )
        }

        when (uiState) {
            is BookDetailUiState.Loading -> {
                BookDetailLoadingView(
                    modifier = Modifier.padding(innerPadding),
                    hero = hero
                )
            }

            is BookDetailUiState.Success -> BookDetailBody(
                modifier = Modifier.padding(innerPadding),
                book = uiState.book,
                hero = hero
            )

            is BookDetailUiState.Error -> BookDetailErrorView(
                modifier = Modifier.padding(innerPadding),
                hero = hero
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar(
    onBackClicked: () -> Unit,
    showNotImplementedToast: () -> Unit
) {
    TopAppBar(
        title = {},
        navigationIcon = {
            IconButton(
                onClick = onBackClicked,
                modifier = Modifier.testTag(BookDetailScreenTestTags.BACK_BUTTON)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                )
            }
        },
        actions = {
            IconButton(
                onClick = showNotImplementedToast,
                modifier = Modifier.testTag(BookDetailScreenTestTags.BOOKMARK_BUTTON)
            ) {
                Icon(
                    imageVector = Icons.Default.BookmarkBorder,
                    contentDescription = stringResource(R.string.cd_bookmark),
                )
            }
        }
    )
}

@Composable
fun BookDetailErrorView(
    modifier: Modifier = Modifier,
    hero: @Composable () -> Unit,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(30.dp)
    ) {
        item {
            hero()
        }
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    stringResource(R.string.book_detail_screen_error_title),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.testTag(BookDetailScreenTestTags.ERROR_TITLE)
                )
                Text(
                    stringResource(R.string.book_detail_screen_error_message),
                    modifier = Modifier.testTag(BookDetailScreenTestTags.ERROR_MESSAGE)
                )
            }
        }
    }
}

@Composable
private fun BookDetailLoadingView(
    modifier: Modifier = Modifier,
    hero: @Composable () -> Unit,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
    ) {
        item {
            hero()
        }
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.testTag(BookDetailScreenTestTags.PROGRESS_BAR)
                )
            }
        }
    }
}

@Composable
fun BookDetailBody(
    modifier: Modifier = Modifier,
    book: FullBookModel,
    hero: @Composable () -> Unit,
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    val notImplementedMessage = stringResource(R.string.not_implemented_yet)
    val showNotImplementedToast =
        { Toast.makeText(context, notImplementedMessage, Toast.LENGTH_SHORT).show() }

    LazyColumn(
        modifier = modifier
            .testTag(BookDetailScreenTestTags.SCREEN)
            .fillMaxSize()
    ) {
        item {
            hero()
        }
        item { BookDetailTitleBlock(book = book) }
        item {
            SegmentedTabControl(
                selectedIndex = selectedTab,
                onTabSelected = { selectedTab = it },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 22.dp)
            )
        }
        item {
            Box(modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 24.dp)) {
                when (selectedTab) {
                    0 -> BookDetailAboutTab(book = book)
                    1 -> BookDetailDetailsTab(book = book)
                }
            }
        }
        item {
            BookDetailBottomCta(
                isForSale = book.isForSale,
                buyLink = book.buyLink,
                onBuyClicked = showNotImplementedToast,
                onSaveClicked = showNotImplementedToast,
            )
        }
    }
}


@Composable
private fun SegmentedTabControl(
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
) {
    val tabs = listOf(
        stringResource(R.string.tab_about) to BookDetailScreenTestTags.TAB_ABOUT,
        stringResource(R.string.tab_details) to BookDetailScreenTestTags.TAB_DETAILS,
    )
    SingleChoiceSegmentedButtonRow(
        modifier = modifier
            .testTag(BookDetailScreenTestTags.TAB_CONTROL)
            .fillMaxWidth()
    ) {
        tabs.forEachIndexed { index, (label, tag) ->
            SegmentedButton(
                selected = selectedIndex == index,
                onClick = { onTabSelected(index) },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
                modifier = Modifier.testTag(tag),
                label = { Text(label) }
            )
        }
    }
}

@Preview
@Composable
private fun BookDetailPreview_Success(
    @PreviewParameter(BookDetailPreviewDataProvider::class) book: FullBookModel
) {
    BookDetailView(
        uiState = BookDetailUiState.Success(book),
        thumbnailUrl = null,
        onBackClicked = {})
}

@Preview
@Composable
private fun BookDetailPreview_Loading(
) {
    BookDetailView(
        uiState = BookDetailUiState.Loading(bookId = ""),
        thumbnailUrl = null,
        onBackClicked = {})
}

@Preview
@Composable
private fun BookDetailPreview_Error(
) {
    BookDetailView(uiState = BookDetailUiState.Error, thumbnailUrl = null, onBackClicked = {})
}

