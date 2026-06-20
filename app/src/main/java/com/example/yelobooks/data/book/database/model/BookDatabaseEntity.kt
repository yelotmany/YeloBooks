package com.example.yelobooks.data.book.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class AccessStatus { SAMPLE, NONE, FULL_PUBLIC_DOMAIN }

@Entity(tableName = "books")
data class BookDatabaseEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subtitle: String?,
    val authors: String,            // joined "Andrew Hunt, David Thomas"
    val publisher: String?,
    val publishedDate: String?,
    val description: String?,       // HTML stripped at mapping time
    val isbn13: String?,
    val pageCount: Int?,
    val categories: String,         // joined
    val averageRating: Double?,     // null when absent → UI hides rating
    val ratingsCount: Int?,
    val language: String?,
    val thumbnailUrl: String?,      // normalized https, &edge=curl stripped
    val previewLink: String?,
    val infoLink: String?,
    val buyLink: String?,
    val viewability: String?,       // drives Preview/Read button
    val accessViewStatus: String?,
    val isForSale: Boolean,
)
