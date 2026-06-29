package com.example.yelobooks.domain.book.interactor

import androidx.paging.LoadStates
import androidx.paging.LoadState.NotLoading
import androidx.paging.PagingData
import com.example.yelobooks.domain.book.model.BookModel
import com.example.yelobooks.domain.book.model.FullBookModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flow

/**
 * Created by Youssef El Otmany on 24/06/2026.
 *
 * Emits a single PagingData with explicit IDLE load states. Without sourceLoadStates, Paging's
 * presenter skips dispatching load states (dispatchLoadStates = false), which means loadStateFlow
 * stays null and asSnapshot's awaitNotLoading blocks forever on hot flows from cachedIn.
 *
 * [bookDetailFlow] drives getBook so callers can simulate success (flowOf(book)) or a failing
 * stream (flow { throw ... }) to exercise the ViewModel's Loading/Success/Error mapping.
 */
class FakeBookInteractor(
    val books: List<BookModel> = emptyList(),
    private val bookDetailFlow: Flow<FullBookModel> = emptyFlow(),
) : BookInteractor {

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

    override fun getBook(id: String): Flow<FullBookModel> = bookDetailFlow
}
