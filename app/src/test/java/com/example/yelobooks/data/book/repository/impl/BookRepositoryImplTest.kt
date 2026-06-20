package com.example.yelobooks.data.book.repository.impl

import com.example.yelobooks.data.book.database.local.FakeBookLocalDataSource
import com.example.yelobooks.data.book.database.mapper.BookDatabaseMapper
import com.example.yelobooks.data.book.database.model.ImageLinksDto
import com.example.yelobooks.data.book.database.model.SaleInfoDto
import com.example.yelobooks.data.book.database.model.VolumeDto
import com.example.yelobooks.data.book.database.model.VolumeInfoDto
import com.example.yelobooks.data.book.database.model.VolumesResponseDto
import com.example.yelobooks.data.book.database.remote.FakeBooksApi
import com.example.yelobooks.data.book.database.utils.impl.FakeHtmlStripper
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import java.io.IOException
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(JUnit4::class)
class BookRepositoryImplTest {

    private val api = FakeBooksApi()
    private val dispatcher = UnconfinedTestDispatcher()
    private lateinit var repository: BookRepositoryImpl
    private lateinit var mapper: BookDatabaseMapper

    @Before
    fun setup() {

        mapper = BookDatabaseMapper(FakeHtmlStripper())
        repository = BookRepositoryImpl(api, FakeBookLocalDataSource(), mapper, dispatcher)
    }

    @Test
    fun refresh_storesAndExposesMappedBooks() = runTest {
        api.response = VolumesResponseDto(
            totalItems = 1,
            items = listOf(
                VolumeDto(
                    id = "id1",
                    volumeInfo = VolumeInfoDto(
                        title = "Dune",
                        authors = listOf("Frank Herbert"),
                        averageRating = 4.5,
                        imageLinks = ImageLinksDto(
                            thumbnail = "http://books.google.com/cover?id=1&edge=curl",
                        ),
                    ),
                    saleInfo = SaleInfoDto(saleability = "FOR_SALE", buyLink = "https://buy"),
                ),
            ),
        )

        val result = repository.refreshHomeFeed("subject:fiction")
        assertTrue(result.isSuccess)

        val model = repository.observeHomeFeed().first().single()
        assertEquals("Dune", model.title)
        assertEquals("Frank Herbert", model.author)
        assertEquals(4.5f, model.rating)
        // cover normalized to https + &edge=curl stripped by the mapper
        assertEquals("https://books.google.com/cover?id=1", model.thumbnailUrl)
    }

    @Test
    fun refresh_returnsFailure_andLeavesCacheIntact_whenApiThrows() = runTest {
        // Seed one cached book, then make the network fail.
        api.response = VolumesResponseDto(
            totalItems = 1,
            items = listOf(VolumeDto(id = "id1", volumeInfo = VolumeInfoDto(title = "Dune"))),
        )
        repository.refreshHomeFeed("subject:fiction")

        api.error = IOException("offline")
        val result = repository.refreshHomeFeed("subject:fiction")

        assertTrue(result.isFailure)
        // cache survives the failed refresh
        assertEquals(1, repository.observeHomeFeed().first().size)
    }

    @Test
    fun refresh_handlesEmptyResponse() = runTest {
        api.response = VolumesResponseDto(totalItems = 0, items = null)  // real 0-results shape
        val result = repository.refreshHomeFeed("subject:fiction")
        assertTrue(result.isSuccess)
        assertTrue(repository.observeHomeFeed().first().isEmpty())
    }
}