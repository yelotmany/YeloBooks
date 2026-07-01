package com.example.yelobooks.data.book.database.model

data class VolumesResponseEntity(
    val totalItems: Int,
    val books: List<BookDatabaseEntity>
)
