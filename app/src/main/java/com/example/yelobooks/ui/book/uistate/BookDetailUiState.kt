package com.example.yelobooks.ui.book.uistate

import com.example.yelobooks.domain.book.model.FullBookModel

sealed class BookDetailUiState(
    val bookId: String,
) {

    class Success(val book: FullBookModel) :
        BookDetailUiState(book.id)

    class Loading(bookId: String) :
        BookDetailUiState(bookId)

    object Error : BookDetailUiState("")
}
