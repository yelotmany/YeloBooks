package com.example.yelobooks.ui.home.viewmodel

/**
 * Created by Youssef El Otmany on 23/06/2026.
 */
sealed interface RefreshState {
    data object Idle : RefreshState
    data object Loading : RefreshState
    data class Error(val error: Throwable) : RefreshState
}