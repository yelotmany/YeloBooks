package com.example.yelobooks.data.book.database.local.impl

import com.example.yelobooks.data.book.database.dao.FakeBookDao
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 20/06/2026.
 *
 * Pure JUnit: the data source only delegates to [com.example.yelobooks.data.book.database.dao.BookDao],
 * so a [FakeBookDao] replaces Room and Robolectric. Real Room behaviour (SQL, ORDER BY) is covered
 * by BookDaoTest.
 */
@RunWith(JUnit4::class)
class BookLocalDataSourceImplTest {

    private lateinit var local: BookLocalDataSourceImpl

    @Before
    fun setup() {
        local = BookLocalDataSourceImpl(FakeBookDao())
    }

    private fun book(id: String, title: String) = BookDatabaseEntity(
        id = id, title = title, subtitle = null, authors = "Author",
        publisher = null, publishedDate = null, description = null, isbn13 = null,
        pageCount = null, categories = "", averageRating = null, ratingsCount = null,
        language = null, thumbnailUrl = null, previewLink = null, infoLink = null,
        buyLink = null, viewability = null, accessViewStatus = null, isForSale = false,
    )

    @Test
    fun saveDataInLocal_persistsRows_observableViaObserveBooks() = runTest {
        local.saveDataInLocal(listOf(book("id1", "Dune"), book("id2", "Foundation")))

        val titles = local.observeBooks().first().map { it.title }
        assertEquals(setOf("Dune", "Foundation"), titles.toSet())   // contents, not Room ordering
    }

    @Test
    fun loadDataFromLocal_populatesBooksIdsSet() = runTest {
        local.saveDataInLocal(listOf(book("id1", "Dune"), book("id2", "Foundation")))

        local.loadDataFromLocal()

        assertEquals(setOf("id1", "id2"), local.booksIds)
    }
}
