package com.example.yelobooks.data.book.mapper

import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 20/06/2026.
 */
@RunWith(JUnit4::class)
class BookDataMapperTest {

    private fun entity(
        thumbnailUrl: String? = "https://cover",
        averageRating: Double? = 4.5,
    ) = BookDatabaseEntity(
        id = "id1", title = "Dune", subtitle = null, authors = "Frank Herbert",
        publisher = null, publishedDate = null, description = null, isbn13 = null,
        pageCount = null, categories = "", averageRating = averageRating, ratingsCount = null,
        language = null, thumbnailUrl = thumbnailUrl, previewLink = null, infoLink = null,
        buyLink = null, viewability = null, accessViewStatus = null, isForSale = false,
    )

    @Test
    fun fromBookDatabaseEntity_mapsCoreFields() {
        val model = BookDataMapper.fromBookDatabaseEntity(entity())
        assertEquals("id1", model.id)
        assertEquals("Dune", model.title)
        assertEquals("Frank Herbert", model.author)   // authors -> author
        assertEquals("https://cover", model.thumbnailUrl)
        assertEquals(4.5f, model.rating)               // Double -> Float
    }

    @Test
    fun fromBookDatabaseEntity_nullThumbnail_becomesEmptyString() {
        assertEquals("", BookDataMapper.fromBookDatabaseEntity(entity(thumbnailUrl = null)).thumbnailUrl)
    }

    @Test
    fun fromBookDatabaseEntity_nullRating_becomesZero() {
        assertEquals(0.0f, BookDataMapper.fromBookDatabaseEntity(entity(averageRating = null)).rating)
    }
}
