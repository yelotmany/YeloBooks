package com.example.yelobooks.data.book.database.local

import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Created by Youssef El Otmany on 22/06/2026.
 *
 */
class FakeBookLocalDataSource : BookLocalDataSource {

    private val rows = MutableStateFlow<List<BookDatabaseEntity>>(emptyList())

    override suspend fun loadDataFromLocal() = Unit   // repository never calls this

    override fun observeBooks(): Flow<List<BookDatabaseEntity>> = rows

    override suspend fun saveDataInLocal(books: List<BookDatabaseEntity>) {
        val merged = rows.value.associateBy { it.id }.toMutableMap()
        books.forEach { merged[it.id] = it }
        rows.value = merged.values.toList()
    }
}
