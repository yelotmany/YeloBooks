package com.example.yelobooks.data.book.database.local

import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import kotlinx.coroutines.flow.Flow

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
interface BookLocalDataSource {

    suspend fun loadDataFromLocal()

    fun observeBooks(): Flow<List<BookDatabaseEntity>>

    suspend fun saveDataInLocal(books: List<BookDatabaseEntity>)
}