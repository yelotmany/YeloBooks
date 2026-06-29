package com.example.yelobooks.data.book.mapper

import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.model.BookEntity
import com.example.yelobooks.data.book.model.FullBookEntity

object BookDataMapper {

    fun fromBookDatabaseEntity(databaseEntity: BookDatabaseEntity): BookEntity {
        return BookEntity(
            databaseEntity.id,
            databaseEntity.title,
            databaseEntity.authors,
            databaseEntity.thumbnailUrl ?: "",
            databaseEntity.averageRating?.toFloat() ?: 0.0f
        )
    }

    fun fullBookDataFromDataEntity(book: BookDatabaseEntity): FullBookEntity {
        return FullBookEntity(
            id = book.id,
            title = book.title,
            subtitle = book.subtitle,
            authors = book.authors,
            publisher = book.publisher,
            publishedDate = book.publishedDate,
            description = book.description,
            isbn13 = book.isbn13,
            pageCount = book.pageCount,
            categories = book.categories,
            averageRating = book.averageRating,
            ratingsCount = book.ratingsCount,
            language = book.language,
            thumbnailUrl = book.thumbnailUrl,
            previewLink = book.previewLink,
            infoLink = book.infoLink,
            buyLink = book.buyLink,
            viewability = book.viewability,
            accessViewStatus = book.accessViewStatus,
            isForSale = book.isForSale,
            isDetailLoaded = book.isDetailLoaded,
        )
    }
}