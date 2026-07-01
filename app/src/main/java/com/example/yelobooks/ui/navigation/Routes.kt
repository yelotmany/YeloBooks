package com.example.yelobooks.ui.navigation

import kotlinx.serialization.Serializable


@Serializable
data object HomeRoute

@Serializable
data object SearchRoute

@Serializable
data object BrowseRoute

@Serializable
data object LibraryRoute

@Serializable
data object ProfileRoute

@Serializable
data class BookDetailRoute(val bookId: String, val thumbnailUrl: String? = null)