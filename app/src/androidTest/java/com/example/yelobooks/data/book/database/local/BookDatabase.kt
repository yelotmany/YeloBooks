package com.example.yelobooks.data.book.database.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.yelobooks.data.book.database.dao.BookDao
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
@Database(entities = [BookDatabaseEntity::class], version = 1, exportSchema = false)
abstract class BookDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
}