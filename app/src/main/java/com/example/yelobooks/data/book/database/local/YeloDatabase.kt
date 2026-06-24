package com.example.yelobooks.data.book.database.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.yelobooks.data.book.database.dao.BookDao
import com.example.yelobooks.data.book.database.dao.RemoteKeyDao
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity

@Database(
    entities = [BookDatabaseEntity::class, RemoteKeyDatabaseEntity::class],
    version = 2,
    exportSchema = false,
)
abstract class YeloDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
    abstract fun remoteKeyDao(): RemoteKeyDao
}
