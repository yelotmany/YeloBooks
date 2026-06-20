package com.example.yelobooks.domain.home.interactor

import com.example.yelobooks.data.book.repository.FakeBookRepository
import com.example.yelobooks.data.book.model.BookEntity
import com.example.yelobooks.domain.home.mapper.BookDomainMapper
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import java.io.IOException
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
@RunWith(JUnit4::class)
class HomeInteractorImplTest {

    private val repository = FakeBookRepository()
    private val interactor = HomeInteractorImpl(repository)

    @Test
    fun homeFeed_delegatesToRepository() = runTest {
        val books = listOf(BookEntity("id1", "Dune", "Frank Herbert", "", null))
        repository.feed.value = books
        assertEquals(books.map(BookDomainMapper::fromBookEntity), interactor.homeFeed().first())
    }

    @Test
    fun refresh_usesCuratedSubjectQuery() = runTest {
        interactor.refresh()
        assertEquals("subject:fiction", repository.lastQuery)
    }

    @Test
    fun refresh_propagatesRepositoryFailure() = runTest {
        repository.refreshResult = Result.failure(IOException())
        assertTrue(interactor.refresh().isFailure)
    }
}