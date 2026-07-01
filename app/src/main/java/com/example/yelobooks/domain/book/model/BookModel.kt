package com.example.yelobooks.domain.book.model

import com.example.yelobooks.data.book.database.model.AccessStatus

data class BookModel(
    val id: String,
    val title: String,
    val author: String,
    val thumbnailUrl: String,
    val rating: Float? = null,
    val publishedDate: String? = null,
    val accessStatus: AccessStatus = AccessStatus.NONE
)