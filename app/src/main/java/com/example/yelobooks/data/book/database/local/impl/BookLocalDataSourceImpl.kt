package com.example.yelobooks.data.book.database.local.impl

import androidx.paging.PagingSource
import androidx.room.withTransaction
import com.example.yelobooks.data.book.database.local.BookLocalDataSource
import com.example.yelobooks.data.book.database.local.YeloDatabase
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
class BookLocalDataSourceImpl @Inject constructor(
    private val database: YeloDatabase
): BookLocalDataSource {

    override suspend fun nextStartIndex(query: String): Int? {
        return database.remoteKeyDao().nextStartIndex(query = query)
    }

    /**
     * Method to save data in local.
     */
    override suspend fun saveDataInLocal(
        books: List<BookDatabaseEntity>,
        remoteKey: RemoteKeyDatabaseEntity,
        isClearDataRequired: Boolean
    ) {

        database.withTransaction {
            if (isClearDataRequired) {
                database.bookDao().clearAll()
                database.remoteKeyDao().clear(remoteKey.query)
            }
            database.bookDao().upsetBookDatabaseEntity(books)   // PK upsert dedupes offset overlap
            database.remoteKeyDao().upsert(
                remoteKey,
            )
        }
    }

    override fun pagingSource(): PagingSource<Int, BookDatabaseEntity>{
        return database.bookDao().pagingSource()
    }

    override suspend fun getBook(id: String): Flow<BookDatabaseEntity> {
        return database.bookDao().getBook(id)
    }

    override suspend fun saveFullBookData(book: BookDatabaseEntity) {
        database.bookDao().updateBook(book)
    }
}