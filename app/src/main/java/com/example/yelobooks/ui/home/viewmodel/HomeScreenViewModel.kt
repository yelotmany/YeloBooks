package com.example.yelobooks.ui.home.viewmodel

import androidx.annotation.VisibleForTesting
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.yelobooks.domain.home.book.BookModel
import com.example.yelobooks.domain.home.interactor.HomeInteractor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 15/06/2026.
 */
@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    homeInteractor: HomeInteractor,
    coroutineScope: CoroutineScope? = null
) : ViewModel() {

    // cachedIn keeps the paged stream alive across config changes and lets the
    // UI collect it more than once without re-fetching.
    val books: Flow<PagingData<BookModel>> =
        homeInteractor.discoveryFeed().cachedIn(coroutineScope ?: viewModelScope)
}
