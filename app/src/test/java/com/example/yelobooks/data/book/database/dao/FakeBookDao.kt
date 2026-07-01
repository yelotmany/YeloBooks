package com.example.yelobooks.data.book.database.dao

import androidx.paging.PagingSource
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Created by Youssef El Otmany on 22/06/2026.
 */
class FakeBookDao : BookDao {

    private val rows = MutableStateFlow<List<BookDatabaseEntity>>(emptyList())

    override fun observeBooks(): Flow<List<BookDatabaseEntity>> = rows

    override suspend fun getIds(): List<String> = rows.value.map { it.id }

    // Paging is exercised against real Room (Robolectric), never this fake.
    override fun pagingSource(): PagingSource<Int, BookDatabaseEntity> =
        throw UnsupportedOperationException("FakeBookDao does not back Paging")

    override suspend fun clearAll() {
        rows.value = emptyList()
    }

    override fun getBook(id: String): Flow<BookDatabaseEntity> {
        TODO("Not yet implemented")
    }

    override suspend fun updateBook(book: BookDatabaseEntity) {
        TODO("Not yet implemented")
    }

    override suspend fun upsetBookDatabaseEntity(books: List<BookDatabaseEntity>) {
        val merged = rows.value.associateBy { it.id }.toMutableMap()
        books.forEach { merged[it.id] = it }   // update existing or append new, preserving order
        rows.value = merged.values.toList()
    }
}
