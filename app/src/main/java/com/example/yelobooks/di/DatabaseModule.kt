package com.example.yelobooks.di

import android.content.Context
import androidx.room.Room
import com.example.yelobooks.data.book.database.dao.BookDao
import com.example.yelobooks.data.book.database.dao.RemoteKeyDao
import com.example.yelobooks.data.book.database.local.YeloDatabase
import com.example.yelobooks.data.book.database.utils.HtmlStripper
import com.example.yelobooks.data.book.database.utils.impl.AndroidHtmlStripper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Created by Youssef El Otmany on 20/06/2026.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun database(@ApplicationContext context: Context): YeloDatabase =
        Room.databaseBuilder(context, YeloDatabase::class.java, "yelo.db")
            // Cached catalog is disposable; rebuild it on schema bumps instead of writing migrations.
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()

    @Provides
    fun bookDao(database: YeloDatabase): BookDao = database.bookDao()

    @Provides
    fun remoteKeyDao(database: YeloDatabase): RemoteKeyDao = database.remoteKeyDao()

    @Provides
    @Singleton
    fun htmlStripper(): HtmlStripper = AndroidHtmlStripper()
}