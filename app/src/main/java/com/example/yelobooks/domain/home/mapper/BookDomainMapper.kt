package com.example.yelobooks.domain.home.mapper

import com.example.yelobooks.data.book.model.BookEntity
import com.example.yelobooks.domain.home.book.BookModel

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
}