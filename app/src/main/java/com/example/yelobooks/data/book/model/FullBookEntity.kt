package com.example.yelobooks.data.book.model

import androidx.room.PrimaryKey

data class FullBookEntity(

    val id: String,
    val title: String,
    val subtitle: String? = null,
    val authors: String,
    val publisher: String? = null,
    val publishedDate: String? = null,
    val description: String? = null,
    val isbn13: String? = null,
    val pageCount: Int? = null,
    val categories: String,
    val averageRating: Double? = null,
    val ratingsCount: Int? = null,
    val language: String? = null,
    val thumbnailUrl: String? = null,
    val previewLink: String? = null,
    val infoLink: String? = null ,
    val buyLink: String? = null,
    val viewability: String? = null,
    val accessViewStatus: String? = null,
    val isForSale: Boolean,
    val isDetailLoaded: Boolean = false
)
