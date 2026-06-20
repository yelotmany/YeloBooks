package com.example.yelobooks.ui.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yelobooks.domain.home.interactor.HomeInteractor
import com.example.yelobooks.ui.home.uistate.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 15/06/2026.
 */
@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val homeInteractor: HomeInteractor,
) : ViewModel() {

    private val refreshState = MutableStateFlow<RefreshState>(RefreshState.Loading)
    val uiState: StateFlow<HomeUiState> =
        combine(homeInteractor.homeFeed(), refreshState) { books, refresh ->
            when {
                books.isNotEmpty() -> HomeUiState.Success(books)
                refresh is RefreshState.Loading -> HomeUiState.Loading
                refresh is RefreshState.Error -> HomeUiState.Error(refresh.error)
                else -> HomeUiState.Success(emptyList())
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState.Loading,
        )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {

            homeInteractor.refresh()
                .onSuccess { refreshState.value = RefreshState.Idle }
                .onFailure { refreshState.value = RefreshState.Error(it) }
        }
    }
}