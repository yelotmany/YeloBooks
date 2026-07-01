package com.example.yelobooks.data.book.database.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {

    @Query(value = "SELECT * FROM books ORDER BY title ASC")
    fun observeBooks(): Flow<List<BookDatabaseEntity>>

    // Paging reads the cached shelf in stable insertion order; Room generates the PagingSource.
    @Query(value = "SELECT * FROM books ORDER BY rowid ASC")
    fun pagingSource(): PagingSource<Int, BookDatabaseEntity>

    @Query(value = "Select id FROM books")
    suspend fun getIds(): List<String>

    @Upsert(entity = BookDatabaseEntity::class)
    suspend fun upsetBookDatabaseEntity(books: List<BookDatabaseEntity>)

    @Query(value = "DELETE FROM books")
    suspend fun clearAll()

    @Query(value = "SELECT * FROM books WHERE id = :id")
    fun getBook(id: String): Flow<BookDatabaseEntity>

    @Update(entity = BookDatabaseEntity::class)
    suspend fun updateBook(book: BookDatabaseEntity)
}