package com.example.yelobooks.ui.home.uistate

import androidx.paging.CombinedLoadStates
import androidx.paging.LoadState

/**
 * Screen-level chrome for Home. The list itself is owned by Paging (LazyPagingItems); this only
 * models what the *whole screen* shows, derived from the paged refresh load state + item count.
 */
sealed interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data object Content : HomeUiState
    data class Error(val error: Throwable) : HomeUiState

    companion object {
        fun from(loadState: CombinedLoadStates, itemCount: Int): HomeUiState =
            when (val refresh = loadState.refresh) {
                is LoadState.Loading -> Loading
                is LoadState.Error -> Error(refresh.error)
                is LoadState.NotLoading -> if (itemCount == 0) Empty else Content
            }
    }
}
