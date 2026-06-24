package com.example.yelobooks.ui.home.uistate

import androidx.paging.CombinedLoadStates
import androidx.paging.LoadState
import androidx.paging.LoadStates
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import java.io.IOException
import kotlin.test.assertEquals

/**
 * Created by Youssef El Otmany on 23/06/2026.
 */
@RunWith(JUnit4::class)
class HomeUiStateTest {

    private val notLoading = LoadState.NotLoading(endOfPaginationReached = false)

    // Drives chrome off the REFRESH load state; prepend/append are irrelevant here.
    private fun loadStates(refresh: LoadState) = CombinedLoadStates(
        refresh = refresh,
        prepend = notLoading,
        append = notLoading,
        source = LoadStates(refresh, notLoading, notLoading),
    )

    @Test
    fun refreshLoading_mapsToLoading() {
        assertEquals(HomeUiState.Loading, HomeUiState.from(loadStates(LoadState.Loading), itemCount = 0))
    }

    @Test
    fun refreshError_mapsToError() {
        val error = IOException("offline")
        assertEquals(
            HomeUiState.Error(error),
            HomeUiState.from(loadStates(LoadState.Error(error)), itemCount = 0),
        )
    }

    @Test
    fun settledWithNoItems_mapsToEmpty() {
        assertEquals(HomeUiState.Empty, HomeUiState.from(loadStates(notLoading), itemCount = 0))
    }

    @Test
    fun settledWithItems_mapsToContent() {
        assertEquals(HomeUiState.Content, HomeUiState.from(loadStates(notLoading), itemCount = 12))
    }
}
