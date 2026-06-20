package com.example.yelobooks.data.book.repository

import com.example.yelobooks.data.book.model.BookEntity
import kotlinx.coroutines.flow.Flow

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */
interface BookRepository {

    fun observeHomeFeed(): Flow<List<BookEntity>>
    suspend fun refreshHomeFeed(query: String): Result<Unit>
}