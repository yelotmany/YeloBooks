package com.example.yelobooks.data.book.repository

import androidx.paging.PagingData
import com.example.yelobooks.data.book.model.BookEntity
import com.example.yelobooks.data.book.model.FullBookEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Created by Youssef El Otmany on 19/06/2026.
 *
 * Emits a single, finite PagingData so `asSnapshot`/`cachedIn` settle and complete under runTest.
 */
class FakeBookRepository : BookRepository {
    var feed: PagingData<BookEntity> = PagingData.empty()
    var lastQuery: String? = null

    override fun discoveryFeed(query: String): Flow<PagingData<BookEntity>> {
        lastQuery = query
        return flowOf(feed)
    }

    override fun getBook(id: String): Flow<FullBookEntity> {
        TODO("Not yet implemented")
    }
}
