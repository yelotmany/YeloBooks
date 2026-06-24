package com.example.yelobooks.di

import com.example.yelobooks.domain.home.interactor.HomeInteractor
import com.example.yelobooks.ui.home.viewmodel.HomeScreenViewModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Created by Youssef El Otmany on 25/06/2026.
 */

@Module
@InstallIn(SingletonComponent::class)
object UIModule {

    @Provides
    fun providesHomeViewModel(interactor: HomeInteractor): HomeScreenViewModel{
        return HomeScreenViewModel(homeInteractor = interactor)
    }
}