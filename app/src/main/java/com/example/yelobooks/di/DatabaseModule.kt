package com.example.yelobooks.di

import android.content.Context
import androidx.core.text.HtmlCompat
import androidx.room.Room
import com.example.yelobooks.data.book.database.dao.BookDao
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
        Room.databaseBuilder(context, YeloDatabase::class.java, "yelo.db").build()

    @Provides
    fun bookDao(database: YeloDatabase): BookDao = database.bookDao()

    @Provides
    @Singleton
    fun htmlStripper(): HtmlStripper = AndroidHtmlStripper()
}