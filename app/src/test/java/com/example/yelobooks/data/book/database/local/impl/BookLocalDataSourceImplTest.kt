package com.example.yelobooks.data.book.database.local.impl

import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.testing.TestPager
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.data.book.database.local.YeloDatabase
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * Created by Youssef El Otmany on 20/06/2026.
 *
 * Robolectric: BookLocalDataSourceImpl drives a Room transaction across BookDao + RemoteKeyDao,
 * so a real in-memory YeloDatabase replaces Room here instead of faking the individual DAOs.
 */
@RunWith(AndroidJUnit4::class)
class BookLocalDataSourceImplTest {

    private val query = "subject:fiction"
    private lateinit var db: YeloDatabase
    private lateinit var local: BookLocalDataSourceImpl

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            YeloDatabase::class.java,
        ).allowMainThreadQueries().build()
        local = BookLocalDataSourceImpl(db)
    }

    @After
    fun teardown() = db.close()

    private fun book(id: String, title: String) = BookDatabaseEntity(
        id = id,
        title = title,
        subtitle = null,
        authors = "Author",
        categories = "",
        isForSale = false,
    )

    @Test
    fun nextStartIndex_returnsNull_whenNoKeyStored() = runTest {
        assertNull(local.nextStartIndex(query))
    }

    @Test
    fun saveDataInLocal_upsertsBooksAndRemoteKey_together() = runTest {
        local.saveDataInLocal(
            books = listOf(book("id1", "Dune"), book("id2", "Foundation")),
            remoteKey = RemoteKeyDatabaseEntity(query = query, nextStartIndex = 2),
            isClearDataRequired = false,
        )

        assertEquals(setOf("id1", "id2"), db.bookDao().getIds().toSet())
        assertEquals(2, local.nextStartIndex(query))
    }

    @Test
    fun saveDataInLocal_clearsStaleData_whenClearRequired() = runTest {
        local.saveDataInLocal(
            books = listOf(book("id1", "Dune")),
            remoteKey = RemoteKeyDatabaseEntity(query = query, nextStartIndex = 1),
            isClearDataRequired = false,
        )

        // A fresh REFRESH replaces the cached shelf and its bookmark entirely.
        local.saveDataInLocal(
            books = listOf(book("id2", "Foundation")),
            remoteKey = RemoteKeyDatabaseEntity(query = query, nextStartIndex = null),
            isClearDataRequired = true,
        )

        assertEquals(listOf("id2"), db.bookDao().getIds())
        assertNull(local.nextStartIndex(query))
    }

    @Test
    fun pagingSource_isBackedByRoom() = runTest {
        local.saveDataInLocal(
            books = listOf(book("id1", "Dune")),
            remoteKey = RemoteKeyDatabaseEntity(query = query, nextStartIndex = null),
            isClearDataRequired = false,
        )

        val pager = TestPager(PagingConfig(pageSize = 10), local.pagingSource())
        val result = pager.refresh() as PagingSource.LoadResult.Page

        assertEquals(listOf("id1"), result.data.map { it.id })
    }
}
