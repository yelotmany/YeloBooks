package com.example.yelobooks.data.book.repository.impl

import androidx.paging.testing.asSnapshot
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.data.book.database.local.YeloDatabase
import com.example.yelobooks.data.book.database.local.impl.BookLocalDataSourceImpl
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.VolumesResponseEntity
import com.example.yelobooks.data.book.database.remote.FakeBookRemoteDataSource
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 19/06/2026.
 *
 * Read from a real in-memory Room with Paging, driven end-to-end by the RemoteMediator.
 */
@RunWith(AndroidJUnit4::class)
class BookRepositoryImplPersistenceTest {

    private lateinit var db: YeloDatabase
    private val remoteDataSource = FakeBookRemoteDataSource()
    private lateinit var repository: BookRepositoryImpl

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            YeloDatabase::class.java,
        ).allowMainThreadQueries().build()
        repository = BookRepositoryImpl(remoteDataSource, BookLocalDataSourceImpl(db))
    }

    @After
    fun teardown() = db.close()

    @Test
    fun discoveryFeed_fetchesAndExposesMappedBooks() = runTest {
        remoteDataSource.response = VolumesResponseEntity(
            totalItems = 1,
            books = listOf(BookDatabaseEntity(
                id = "id1", title = "Dune",
                subtitle = null,
                authors = "Frank Herbert",
                categories = "", averageRating = 4.5,
                thumbnailUrl = "https://books.google.com/cover?id=1",
                isForSale = false,
            )),
        )

        val snapshot = repository.discoveryFeed("subject:fiction").asSnapshot()

        assertEquals(1, snapshot.size)
        val result = snapshot.first()
        assertEquals("Dune", result.title)
        assertEquals("Frank Herbert", result.author)
        assertEquals(4.5f, result.rating)
        assertEquals("https://books.google.com/cover?id=1", result.thumbnailUrl)
    }

    @Test
    fun discoveryFeed_emptyResponse_exposesNothing() = runTest {
        remoteDataSource.response = VolumesResponseEntity(totalItems = 0, books = emptyList())
        assertEquals(0, repository.discoveryFeed("subject:fiction").asSnapshot().size)
    }
}
