package com.example.yelobooks.data.book.database.local.impl

import com.example.yelobooks.data.book.database.dao.BookDao
import com.example.yelobooks.data.book.database.local.BookLocalDataSource
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
class BookLocalDataSourceImpl @Inject constructor(
    private val bookDao: BookDao
): BookLocalDataSource {

    // Set to save books id to check existence in memory without operate in database.
    lateinit var booksIds: Set<String>

    override suspend fun loadDataFromLocal() {
        booksIds = bookDao.getIds().toSet()
    }

    override fun observeBooks(): Flow<List<BookDatabaseEntity>> {
        return bookDao.observeBooks()
    }

    /**
     * Method to save data in local.
     * TODO: check for non existing books in remote and delete them from local, we need to considerate pagination too.
     */
    override suspend fun saveDataInLocal(books: List<BookDatabaseEntity>) {
        bookDao.upsetBookDatabaseEntity(books)
    }
}