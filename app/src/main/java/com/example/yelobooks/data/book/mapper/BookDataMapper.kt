package com.example.yelobooks.data.book.mapper

import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.model.BookEntity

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
}