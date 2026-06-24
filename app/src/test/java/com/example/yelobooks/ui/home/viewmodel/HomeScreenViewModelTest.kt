package com.example.yelobooks.ui.home.viewmodel

import androidx.paging.testing.asSnapshot
import com.example.yelobooks.domain.home.book.BookModel
import com.example.yelobooks.domain.home.interactor.FakeHomeInteractor
import com.example.yelobooks.testutils.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 24/06/2026.
 */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(JUnit4::class)
class HomeScreenViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private fun getBook(id: String, title: String) = BookModel(
        id = id,
        title = title,
        author = "Author of $title",
        thumbnailUrl = "cover of $title"
    )

    @Test
    fun books_emitsItemsFromInteractor() = runTest {
        val books = listOf(
            getBook(id = "1", title = "Dune"),
            getBook(id = "2", title = "Neuromancer"),
        )

        //We need a scope to use in cachedIn method
        val viewModel = HomeScreenViewModel(
            homeInteractor = FakeHomeInteractor(books = books),
            coroutineScope = backgroundScope
        )

        val snapshot: List<BookModel> = viewModel.books.asSnapshot()

        assertEquals(books, snapshot)
    }
}
