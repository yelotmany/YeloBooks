package com.example.yelobooks.domain.home.interactor

import androidx.paging.LoadStates
import androidx.paging.LoadState.NotLoading
import androidx.paging.PagingData
import com.example.yelobooks.domain.home.book.BookModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Created by Youssef El Otmany on 24/06/2026.
 *
 * Emits a single PagingData with explicit IDLE load states. Without sourceLoadStates, Paging's
 * presenter skips dispatching load states (dispatchLoadStates = false), which means loadStateFlow
 * stays null and asSnapshot's awaitNotLoading blocks forever on hot flows from cachedIn.
 */
class FakeHomeInteractor(
    val books: List<BookModel>
) : HomeInteractor {

    override fun discoveryFeed(): Flow<PagingData<BookModel>> = flow {
        emit(
            PagingData.from(
                data = books,
                // We want to force dispatchLoadStates = true so loadStateFlow is updated
                // after collectFrom and awaitNotLoading can resolve.
                sourceLoadStates = LoadStates(
                    refresh = NotLoading(endOfPaginationReached = false),
                    prepend = NotLoading(endOfPaginationReached = true),
                    append = NotLoading(endOfPaginationReached = true),
                )
            )
        )
    }
}
