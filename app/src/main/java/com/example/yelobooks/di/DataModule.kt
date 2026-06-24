package com.example.yelobooks.di

import com.example.yelobooks.data.book.repository.BookRepository
import com.example.yelobooks.data.book.repository.impl.BookRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.example.yelobooks.data.book.database.local.BookLocalDataSource
import com.example.yelobooks.data.book.database.local.impl.BookLocalDataSourceImpl
import com.example.yelobooks.data.book.database.remote.BookRemoteDataSource
import com.example.yelobooks.data.book.database.remote.impl.RemoteDataSourceImpl

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    abstract fun bindBookRepository(impl: BookRepositoryImpl): BookRepository

    @Binds
    abstract fun bindBookLocalDatabase(impl: BookLocalDataSourceImpl): BookLocalDataSource

    @Binds
    abstract fun bindRemoteDataSource(impl : RemoteDataSourceImpl): BookRemoteDataSource
}