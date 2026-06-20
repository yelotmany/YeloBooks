package com.example.yelobooks.data.book.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {

    @Query(value = "SELECT * FROM books ORDER BY title ASC")
    fun observeBooks(): Flow<List<BookDatabaseEntity>>

    @Query(value = "Select id FROM books")
    suspend fun getIds(): List<String>

    @Upsert(entity = BookDatabaseEntity::class)
    suspend fun upsetBookDatabaseEntity(books: List<BookDatabaseEntity>)
}