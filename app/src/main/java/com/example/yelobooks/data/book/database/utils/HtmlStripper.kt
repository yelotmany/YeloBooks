package com.example.yelobooks.data.book.database.utils

/**
 * Strips HTML markup from a nullable string into clean plain text.
 */
fun interface HtmlStripper {
    fun strip(html: String?): String
}