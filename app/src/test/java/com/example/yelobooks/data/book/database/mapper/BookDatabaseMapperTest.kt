package com.example.yelobooks.data.book.database.mapper

import com.example.yelobooks.data.book.database.model.AccessInfoDto
import com.example.yelobooks.data.book.database.model.ImageLinksDto
import com.example.yelobooks.data.book.database.model.IndustryIdentifierDto
import com.example.yelobooks.data.book.database.model.SaleInfoDto
import com.example.yelobooks.data.book.database.model.VolumeDto
import com.example.yelobooks.data.book.database.model.VolumeInfoDto
import com.example.yelobooks.data.book.database.utils.impl.FakeHtmlStripper
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Created by Youssef El Otmany on 20/06/2026.
 */
@RunWith(JUnit4::class)
class BookDatabaseMapperTest {

    lateinit var mapper: BookDatabaseMapper


    @Before
    fun setUp() {
        mapper = BookDatabaseMapper(htmlStripper = FakeHtmlStripper())
    }

    @Test
    fun fromVolumeDto_joinsAuthorsAndCategories() {
        val entity = mapper.fromVolumeDto(
            VolumeDto(
                id = "id1",
                volumeInfo = VolumeInfoDto(
                    authors = listOf("Frank Herbert", "Brian Herbert"),
                    categories = listOf("Sci-Fi", "Classic"),
                ),
            ),
        )
        assertEquals("Frank Herbert, Brian Herbert", entity.authors)
        assertEquals("Sci-Fi, Classic", entity.categories)
    }

    @Test
    fun fromVolumeDto_picksIsbn13FromIdentifiers() {
        val entity = mapper.fromVolumeDto(
            VolumeDto(
                id = "id1",
                volumeInfo = VolumeInfoDto(
                    industryIdentifiers = listOf(
                        IndustryIdentifierDto(type = "ISBN_10", identifier = "0441013597"),
                        IndustryIdentifierDto(type = "ISBN_13", identifier = "9780441013593"),
                    ),
                ),
            ),
        )
        assertEquals("9780441013593", entity.isbn13)
    }

    @Test
    fun fromVolumeDto_normalizesCoverUrl() {
        val entity = mapper.fromVolumeDto(
            VolumeDto(
                id = "id1",
                volumeInfo = VolumeInfoDto(
                    imageLinks = ImageLinksDto(
                        thumbnail = "http://books.google.com/cover?id=1&edge=curl",
                    ),
                ),
            ),
        )
        assertEquals("https://books.google.com/cover?id=1", entity.thumbnailUrl)
    }

    @Test
    fun fromVolumeDto_stripsHtmlParameter() {
        val entity = mapper.fromVolumeDto(
            VolumeDto(
                id = "id1",
                volumeInfo = VolumeInfoDto(description = "<b>Epic</b> tale"),

                ),
        )
        assertEquals("<b>Epic</b> tale", entity.description)
    }

    @Test
    fun fromVolumeDto_isForSale_onlyWhenSaleabilityIsForSale() {
        fun saleability(value: String?) = mapper.fromVolumeDto(
            VolumeDto(id = "id1", saleInfo = SaleInfoDto(saleability = value)),
        ).isForSale

        assertTrue(saleability("FOR_SALE"))
        assertFalse(saleability("NOT_FOR_SALE"))
        assertFalse(saleability(null))
    }

    @Test
    fun fromVolumeDto_missingVolumeInfo_fallsBackToDefaults() {
        val entity = mapper.fromVolumeDto(VolumeDto(id = "id1"))
        assertEquals("id1", entity.id)
        assertEquals("", entity.title)         // orEmpty()
        assertEquals("", entity.authors)       // orEmpty()
        assertEquals("", entity.categories)    // orEmpty()
        assertNull(entity.averageRating)       // stays null when absent
        assertNull(entity.thumbnailUrl)
        assertFalse(entity.isForSale)
    }

    @Test
    fun fromVolumeDto_carriesAccessInfo() {
        val entity = mapper.fromVolumeDto(
            VolumeDto(
                id = "id1",
                accessInfo = AccessInfoDto(viewability = "PARTIAL", accessViewStatus = "SAMPLE"),
            ),
        )
        assertEquals("PARTIAL", entity.viewability)
        assertEquals("SAMPLE", entity.accessViewStatus)
    }
}
