package com.example.yelobooks.data.book.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class AccessStatus { SAMPLE, NONE, FULL_PUBLIC_DOMAIN }

@Entity(tableName = "books")
data class BookDatabaseEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subtitle: String? = null,
    val authors: String, // joined "Andrew Hunt, David Thomas"
    val publisher: String? = null,
    val publishedDate: String? = null,
    val description: String? = null,
    val isbn13: String? = null,
    val pageCount: Int? = null,
    val categories: String,         // joined
    val averageRating: Double? = null,     // null when absent → UI hides rating
    val ratingsCount: Int? = null,
    val language: String? = null,
    val thumbnailUrl: String? = null,      // normalized https, &edge=curl stripped
    val previewLink: String? = null,
    val infoLink: String? = null ,
    val buyLink: String? = null,
    val viewability: String? = null,       // drives Preview/Read button
    val accessViewStatus: String? = null,
    val isForSale: Boolean,
    val isDetailLoaded: Boolean = false
)
