package com.example.yelobooks.domain.book.mapper

import com.example.yelobooks.data.book.database.model.AccessStatus
import com.example.yelobooks.data.book.model.BookEntity
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 20/06/2026.
 */
@RunWith(JUnit4::class)
class BookDomainMapperTest {

    @Test
    fun fromBookEntity_copiesEveryFieldIntoModel() {
        val entity = BookEntity(
            id = "id1",
            title = "Dune",
            author = "Frank Herbert",
            thumbnailUrl = "https://cover",
            rating = 4.5f,
            publishedDate = "1965",
            accessStatus = AccessStatus.SAMPLE,
        )

        val model = BookDomainMapper.fromBookEntity(entity)

        assertEquals(entity.id, model.id)
        assertEquals(entity.title, model.title)
        assertEquals(entity.author, model.author)
        assertEquals(entity.thumbnailUrl, model.thumbnailUrl)
        assertEquals(entity.rating, model.rating)
        assertEquals(entity.publishedDate, model.publishedDate)
        assertEquals(entity.accessStatus, model.accessStatus)
    }
}
