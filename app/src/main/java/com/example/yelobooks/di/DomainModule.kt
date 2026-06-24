package com.example.yelobooks.di

import com.example.yelobooks.domain.home.interactor.HomeInteractor
import com.example.yelobooks.domain.home.interactor.HomeInteractorImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainModule {

    @Binds
    abstract fun bindHomeInteractor(impl: HomeInteractorImpl): HomeInteractor
}