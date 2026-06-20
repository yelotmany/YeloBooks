package com.example.yelobooks.data.book.repository

import com.example.yelobooks.data.book.model.BookEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
class FakeBookRepository : BookRepository {
    val feed = MutableStateFlow<List<BookEntity>>(emptyList())
    var refreshResult: Result<Unit> = Result.success(Unit)
    var lastQuery: String? = null

    override fun observeHomeFeed(): Flow<List<BookEntity>> = feed
    override suspend fun refreshHomeFeed(query: String): Result<Unit> {
        lastQuery = query
        return refreshResult
    }
}