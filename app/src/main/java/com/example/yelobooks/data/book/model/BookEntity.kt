package com.example.yelobooks.data.book.model

enum class AccessStatus { SAMPLE, NONE, FULL_PUBLIC_DOMAIN }

data class BookEntity(
    val id: String,
    val title: String,
    val author: String, // first author, or joined; empty if unknown
    val thumbnailUrl: String, // cleaned https cover url, "" if none
    val rating: Float? = null, // null on lite rows (shelves/browse)
    val publishedDate: String? = null, // raw API string: "2011-10-24" | "2005" | "1989-05"
    val accessStatus: AccessStatus = AccessStatus.NONE
)
