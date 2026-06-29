package com.example.yelobooks.domain.book.mapper

import com.example.yelobooks.data.book.model.BookEntity
import com.example.yelobooks.data.book.model.FullBookEntity
import com.example.yelobooks.domain.book.model.BookModel
import com.example.yelobooks.domain.book.model.FullBookModel

object BookDomainMapper {

    fun fromBookEntity(entity: BookEntity): BookModel{
        return BookModel(
            id = entity.id,
            title = entity.title,
            author = entity.author,
            thumbnailUrl = entity.thumbnailUrl,
            rating = entity.rating,
            publishedDate = entity.publishedDate,
            accessStatus = entity.accessStatus,
        )
    }

    fun fromFullBookEntity(book: FullBookEntity): FullBookModel{
        return FullBookModel(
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