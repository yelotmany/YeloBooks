package com.example.yelobooks.data.book.database.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.yelobooks.data.book.database.dao.BookDao
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity

@Database(entities = [BookDatabaseEntity::class], version = 1, exportSchema = false)
abstract class YeloDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
}
