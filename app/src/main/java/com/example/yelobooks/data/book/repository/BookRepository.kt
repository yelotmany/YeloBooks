package com.example.yelobooks.data.book.repository

import androidx.paging.PagingData
import com.example.yelobooks.data.book.model.BookEntity
import kotlinx.coroutines.flow.Flow

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */
interface BookRepository {

    /** Offline-first, paged discovery shelf for [query]; backed by Room + a RemoteMediator. */
    fun discoveryFeed(query: String): Flow<PagingData<BookEntity>>
}
