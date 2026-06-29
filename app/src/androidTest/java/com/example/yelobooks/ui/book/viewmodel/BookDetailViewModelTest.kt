package com.example.yelobooks.ui.book.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.domain.book.interactor.FakeBookInteractor
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.testutils.MainDispatcherRule
import com.example.yelobooks.ui.book.uistate.BookDetailUiState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals
import kotlin.test.assertIs

/**
 * SavedStateHandle.toRoute<BookDetailRoute>() decodes the route arguments using Android's NavType
 * backing, which is available in this instrumented environment.
 */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(AndroidJUnit4::class)
class BookDetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val book = FullBookModel(
        id = "book-1",
        title = "The Pragmatic Programmer",
        authors = "Andrew Hunt, David Thomas",
        categories = "Computers",
        isForSale = true,
    )

    private fun savedStateHandle(
        bookId: String = "book-1",
        thumbnailUrl: String? = "https://example.com/cover.jpg",
    ) = SavedStateHandle(
        mapOf(
            "bookId" to bookId,
            "thumbnailUrl" to thumbnailUrl,
        )
    )

    @Test
    fun uiState_initialValueIsLoadingWithRouteBookId() {
        val viewModel = BookDetailViewModel(
            savedStateHandle = savedStateHandle(bookId = "book-1"),
            interactor = FakeBookInteractor(),
        )

        val initial = assertIs<BookDetailUiState.Loading>(viewModel.uiState.value)
        assertEquals("book-1", initial.bookId)
    }

    @Test
    fun uiState_emitsSuccessWhenInteractorEmitsBook() = runTest {
        val viewModel = BookDetailViewModel(
            savedStateHandle = savedStateHandle(),
            interactor = FakeBookInteractor(bookDetailFlow = flowOf(book)),
        )

        val state = viewModel.uiState.first { it !is BookDetailUiState.Loading }

        val success = assertIs<BookDetailUiState.Success>(state)
        assertEquals(book, success.book)
    }

    @Test
    fun uiState_emitsErrorWhenInteractorThrows() = runTest {
        val viewModel = BookDetailViewModel(
            savedStateHandle = savedStateHandle(),
            interactor = FakeBookInteractor(
                bookDetailFlow = flow { throw RuntimeException("exception") }
            ),
        )

        val state = viewModel.uiState.first { it !is BookDetailUiState.Loading }

        assertIs<BookDetailUiState.Error>(state)
    }

    @Test
    fun thumbnailUrl_exposedFromRoute() {
        val viewModel = BookDetailViewModel(
            savedStateHandle = savedStateHandle(thumbnailUrl = "https://example.com/cover.jpg"),
            interactor = FakeBookInteractor(),
        )

        assertEquals("https://example.com/cover.jpg", viewModel.thumbnailUrl)
    }

    @Test
    fun thumbnailUrl_isNullWhenAbsentFromRoute() {
        val viewModel = BookDetailViewModel(
            savedStateHandle = savedStateHandle(thumbnailUrl = null),
            interactor = FakeBookInteractor(),
        )

        assertEquals(null, viewModel.thumbnailUrl)
    }
}
