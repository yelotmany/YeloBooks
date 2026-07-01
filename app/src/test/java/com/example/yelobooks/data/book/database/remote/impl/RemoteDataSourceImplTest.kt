package com.example.yelobooks.data.book.database.remote.impl

import com.example.yelobooks.data.book.database.mapper.BookDatabaseMapper
import com.example.yelobooks.data.book.database.model.VolumeDto
import com.example.yelobooks.data.book.database.model.VolumeInfoDto
import com.example.yelobooks.data.book.database.model.VolumesResponseDto
import com.example.yelobooks.data.book.database.remote.FakeBooksApi
import com.example.yelobooks.data.book.database.utils.impl.FakeHtmlStripper
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 24/06/2026.
 */
@RunWith(JUnit4::class)
class RemoteDataSourceImplTest {

    private val api = FakeBooksApi()
    private lateinit var remoteDataSource: RemoteDataSourceImpl

    @Before
    fun setup() {
        remoteDataSource = RemoteDataSourceImpl(api, BookDatabaseMapper(FakeHtmlStripper()))
    }

    @Test
    fun searchVolumes_mapsEachItem_andCarriesTotalItems() = runTest {
        api.response = VolumesResponseDto(
            totalItems = 57,
            items = listOf(
                VolumeDto(id = "id1", volumeInfo = VolumeInfoDto(title = "Dune")),
                VolumeDto(id = "id2", volumeInfo = VolumeInfoDto(title = "Foundation")),
            ),
        )

        val result = remoteDataSource.searchVolumes(query = "subject:fiction")

        assertEquals(57, result.totalItems)
        assertEquals(listOf("id1", "id2"), result.books.map { it.id })
        assertEquals(listOf("Dune", "Foundation"), result.books.map { it.title })
    }

    @Test
    fun searchVolumes_nullItems_mapsToEmptyBooks() = runTest {
        api.response = VolumesResponseDto(totalItems = 0, items = null)   // real 0-results shape

        val result = remoteDataSource.searchVolumes(query = "subject:fiction")

        assertEquals(0, result.totalItems)
        assertEquals(emptyList(), result.books)
    }
}
