package com.example.yelobooks.data.book.database.local

import androidx.paging.PagingSource
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity
import kotlinx.coroutines.flow.Flow

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
interface BookLocalDataSource {

    suspend fun nextStartIndex(query: String): Int?

    suspend fun saveDataInLocal(
        books: List<BookDatabaseEntity>,
        remoteKey: RemoteKeyDatabaseEntity,
        isClearDataRequired: Boolean
    )

    fun pagingSource(): PagingSource<Int, BookDatabaseEntity>

    suspend fun getBook(id: String): Flow<BookDatabaseEntity>

    suspend fun saveFullBookData(book: BookDatabaseEntity)
}