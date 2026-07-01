package com.example.yelobooks.ui.book.uistate

import com.example.yelobooks.domain.book.model.FullBookModel
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertEquals

@RunWith(JUnit4::class)
class BookDetailUiStateTest {

    private val book = FullBookModel(
        id = "book-42",
        title = "Title",
        authors = "Author",
        categories = "",
        isForSale = false,
    )

    @Test
    fun success_bookIdIsDerivedFromBook() {
        val state = BookDetailUiState.Success(book)

        assertEquals("book-42", state.bookId)
        assertEquals(book, state.book)
    }

    @Test
    fun loading_bookIdIsPassedThrough() {
        val state = BookDetailUiState.Loading("book-7")

        assertEquals("book-7", state.bookId)
    }

    @Test
    fun error_bookIdIsEmpty() {
        assertEquals("", BookDetailUiState.Error.bookId)
    }
}
