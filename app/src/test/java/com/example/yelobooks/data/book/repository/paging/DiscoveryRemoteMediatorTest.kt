package com.example.yelobooks.data.book.repository.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingConfig
import androidx.paging.PagingState
import androidx.paging.RemoteMediator.MediatorResult
import com.example.yelobooks.data.book.database.local.FakeBookLocalDataSource
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.VolumesResponseEntity
import com.example.yelobooks.data.book.database.remote.FakeBookRemoteDataSource
import com.example.yelobooks.data.book.paging.DiscoveryRemoteMediator
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import java.io.IOException
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Created by Youssef El Otmany on 24/06/2026.
 */
@OptIn(ExperimentalPagingApi::class)
@RunWith(JUnit4::class)
class DiscoveryRemoteMediatorTest {


    private val query = "subject:fiction"
    private val localDataSource = FakeBookLocalDataSource()
    private val remoteDataSource = FakeBookRemoteDataSource()
    private lateinit var mediator: DiscoveryRemoteMediator

    @Before
    fun setup() {
        mediator = DiscoveryRemoteMediator(query, remoteDataSource, localDataSource)
    }

    private fun book(id: String) = BookDatabaseEntity(
        id = id, title = id,
        authors = "Author",
        categories = "",
        isForSale = false,
    )

    private fun response(totalItems: Int, ids: List<String>) = VolumesResponseEntity(
        totalItems = totalItems,
        books = ids.map(::book),
    )

    private fun emptyState() = PagingState<Int, BookDatabaseEntity>(
        pages = emptyList(),
        anchorPosition = null,
        config = PagingConfig(pageSize = 20),
        leadingPlaceholderCount = 0,
    )

    @Test
    fun refresh_storesBooks_andAdvancesKey() = runTest {
        remoteDataSource.response = response(totalItems = 100, ids = listOf("a", "b"))

        val result = mediator.load(LoadType.REFRESH, emptyState())

        assertTrue(result is MediatorResult.Success)
        assertFalse(result.endOfPaginationReached)
        assertEquals(listOf("a", "b"), localDataSource.booksFlow.value.map { it.id })
        assertEquals(2, localDataSource.nextStartIndex(query))   // startIndex 0 + 2 loaded
    }

    @Test
    fun refresh_reachesEnd_whenTotalItemsConsumed() = runTest {
        remoteDataSource.response = response(totalItems = 2, ids = listOf("a", "b"))

        val result = mediator.load(LoadType.REFRESH, emptyState())

        assertTrue((result as MediatorResult.Success).endOfPaginationReached)
        assertNull(localDataSource.nextStartIndex(query))   // null = no further pages
    }

    @Test
    fun refresh_returnsEndOfPagination_whenApiReturnsNoItems() = runTest {
        remoteDataSource.response = response(totalItems = 0, ids = emptyList())

        val state = PagingState<Int, BookDatabaseEntity>(
            pages = emptyList(),
            anchorPosition = null,
            config = PagingConfig(pageSize = 20),
            leadingPlaceholderCount = 0,
        )
        val result = mediator.load(LoadType.REFRESH, state)

        assertTrue ((result) is MediatorResult.Success)
        assertTrue((result).endOfPaginationReached)
    }

    @Test
    fun append_withoutStoredKey_endsImmediately() = runTest {
        val result = mediator.load(LoadType.APPEND, emptyState())
        assertTrue((result as MediatorResult.Success).endOfPaginationReached)
    }

    @Test
    fun apiFailure_returnsError() = runTest {
        remoteDataSource.error = IOException("offline")

        val result = mediator.load(LoadType.REFRESH, emptyState())

        assertTrue(result is MediatorResult.Error)
    }
}
