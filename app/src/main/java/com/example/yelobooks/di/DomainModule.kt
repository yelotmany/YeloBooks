package com.example.yelobooks.di

import com.example.yelobooks.domain.book.interactor.BookInteractor
import com.example.yelobooks.domain.book.interactor.BookInteractorImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainModule {

    @Binds
    abstract fun bindHomeInteractor(impl: BookInteractorImpl): BookInteractor
}