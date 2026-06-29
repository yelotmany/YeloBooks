package com.example.yelobooks.ui.book.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.yelobooks.domain.book.interactor.BookInteractor
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.uistate.BookDetailUiState
import com.example.yelobooks.ui.navigation.BookDetailRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 26/06/2026.
 */
@HiltViewModel
class BookDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    interactor: BookInteractor
) : ViewModel() {

    private val bookId = savedStateHandle.toRoute<BookDetailRoute>().bookId
    val thumbnailUrl = savedStateHandle.toRoute<BookDetailRoute>().thumbnailUrl

    val uiState: StateFlow<BookDetailUiState> =
        interactor.getBook(bookId)
            .map<FullBookModel, BookDetailUiState> { BookDetailUiState.Success(it) }
            .catch { emit(BookDetailUiState.Error) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = BookDetailUiState.Loading(bookId),
            )
}