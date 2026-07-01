package com.example.yelobooks.domain.book.interactor

import androidx.paging.PagingData
import androidx.paging.testing.asSnapshot
import com.example.yelobooks.data.book.database.model.AccessStatus
import com.example.yelobooks.data.book.model.BookEntity
import com.example.yelobooks.data.book.repository.FakeBookRepository
import com.example.yelobooks.domain.book.model.BookModel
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
 * Created by Youssef El Otmany on 19/06/2026.
 */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(JUnit4::class)
class BookInteractorImplTest {

    // asSnapshot drives Paging's presenter on Dispatchers.Main — share one scheduler with runTest.
    private val dispatcher = UnconfinedTestDispatcher()

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule(dispatcher)

    private val repository = FakeBookRepository()
    private val interactor = BookInteractorImpl(repository)

    @Test
    fun discoveryFeed_mapsEntitiesToDomainModels() = runTest(dispatcher) {
        repository.feed = PagingData.from(
            listOf(BookEntity("id1", "Dune", "Frank Herbert", "cover", 4.5f, "1965")),
        )

        val snapshot = interactor.discoveryFeed().asSnapshot()

        assertEquals(
            listOf(
                BookModel(
                    id = "id1", title = "Dune", author = "Frank Herbert",
                    thumbnailUrl = "cover", rating = 4.5f, publishedDate = "1965",
                    accessStatus = AccessStatus.NONE,
                ),
            ),
            snapshot,
        )
    }

    @Test
    fun discoveryFeed_usesCuratedSubjectQuery() = runTest(dispatcher) {
        interactor.discoveryFeed().asSnapshot()
        assertEquals("subject:fiction", repository.lastQuery)
    }
}
