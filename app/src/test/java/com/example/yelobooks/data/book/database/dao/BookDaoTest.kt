package com.example.yelobooks.data.book.database.dao

import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.testing.TestPager
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.data.book.database.local.BookDatabase
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.jvm.java

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
@RunWith(AndroidJUnit4::class)   // runs on Robolectric from the test/ source set
class BookDaoTest {

    private lateinit var db: BookDatabase
    private lateinit var dao: BookDao

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            BookDatabase::class.java,
        ).allowMainThreadQueries().build()
        dao = db.bookDao()
    }

    @After
    fun teardown() = db.close()

    private fun book(id: String, title: String) = BookDatabaseEntity(
        id = id, title = title, subtitle = null, authors = "Author",
        publisher = null, publishedDate = null, description = null, isbn13 = null,
        pageCount = null, categories = "", averageRating = null, ratingsCount = null,
        language = null, thumbnailUrl = null, previewLink = null, infoLink = null,
        buyLink = null, viewability = null, accessViewStatus = null, isForSale = false,
    )

    @Test
    fun upsert_insertsNewBooks() = runTest {
        dao.upsetBookDatabaseEntity(listOf(book("id1", "Dune")))
        assertEquals(1, dao.observeBooks().first().size)
    }

    @Test
    fun getIds_returnsAllRowIds() = runTest {
        dao.upsetBookDatabaseEntity(listOf(book("id1", "Dune"), book("id2", "Foundation")))
        assertEquals(setOf("id1", "id2"), dao.getIds().toSet())
    }

    @Test
    fun observeBooks_ordersByTitleAscending() = runTest {
        // Insert out of alphabetical order; the @Query ORDER BY title ASC must sort them.
        dao.upsetBookDatabaseEntity(
            listOf(book("id1", "Foundation"), book("id2", "Dune"), book("id3", "Hyperion")),
        )
        val titles = dao.observeBooks().first().map { it.title }
        assertEquals(listOf("Dune", "Foundation", "Hyperion"), titles)
    }

    @Test
    fun clearAll_removesEveryRow() = runTest {
        dao.upsetBookDatabaseEntity(listOf(book("id1", "Dune"), book("id2", "Foundation")))

        dao.clearAll()

        assertEquals(emptyList<String>(), dao.getIds())
    }

    @Test
    fun pagingSource_ordersByInsertionOrder() = runTest {
        // Insertion order, not title order — Paging reads the shelf via rowid, observeBooks via title.
        dao.upsetBookDatabaseEntity(
            listOf(book("id1", "Foundation"), book("id2", "Dune"), book("id3", "Hyperion")),
        )

        val pager = TestPager(PagingConfig(pageSize = 10), dao.pagingSource())
        val result = pager.refresh() as PagingSource.LoadResult.Page

        assertEquals(listOf("id1", "id2", "id3"), result.data.map { it.id })
    }
}