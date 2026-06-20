package com.example.yelobooks.di

import com.example.yelobooks.data.book.repository.BookRepository
import com.example.yelobooks.data.book.repository.impl.BookRepositoryImpl
import com.example.yelobooks.domain.home.interactor.HomeInteractor
import com.example.yelobooks.domain.home.interactor.HomeInteractorImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.example.yelobooks.data.book.database.local.BookLocalDataSource
import com.example.yelobooks.data.book.database.local.impl.BookLocalDataSourceImpl

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainBindModule {
    @Binds
    abstract fun bindBookRepository(impl: BookRepositoryImpl): BookRepository

    @Binds
    abstract fun bindHomeInteractor(impl: HomeInteractorImpl): HomeInteractor

    @Binds
    abstract fun bindBookLocalDatabase(impl: BookLocalDataSourceImpl): BookLocalDataSource
}