package com.example.yelobooks.domain.home.interactor

import com.example.yelobooks.domain.home.book.BookModel
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
class FakeHomeInteractor(
    initialFeed: List<BookModel> = emptyList(),
) : HomeInteractor {

    val feed = MutableStateFlow(initialFeed)

    var refreshResult: Result<Unit> = Result.success(Unit)
    var refreshCount = 0
        private set

    // When set, refresh() suspends here until completed — lets a test hold
    // the network call in flight and assert the Loading state.
    var gate: CompletableDeferred<Unit>? = null

    override fun homeFeed(): Flow<List<BookModel>> = feed

    override suspend fun refresh(): Result<Unit> {
        refreshCount++
        gate?.await()
        return refreshResult
    }
}