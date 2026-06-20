package com.example.yelobooks.ui.home.uistate

import com.example.yelobooks.domain.home.book.BookModel


sealed interface HomeUiState{

    data object Loading: HomeUiState
    data class Success(
        val books: List<BookModel>
    ): HomeUiState
    data class Error(val error: Throwable): HomeUiState
}
