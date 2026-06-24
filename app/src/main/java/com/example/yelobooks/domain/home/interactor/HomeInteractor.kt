package com.example.yelobooks.domain.home.interactor

import androidx.paging.PagingData
import androidx.paging.map
import com.example.yelobooks.data.book.repository.BookRepository
import com.example.yelobooks.domain.home.book.BookModel
import com.example.yelobooks.domain.home.mapper.BookDomainMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */

interface HomeInteractor {
    fun discoveryFeed(): Flow<PagingData<BookModel>>
}

class HomeInteractorImpl @Inject constructor(
    private val repository: BookRepository,
) : HomeInteractor {

    override fun discoveryFeed(): Flow<PagingData<BookModel>> =
        repository.discoveryFeed(HOME_FEED_QUERY)
            .map { paging -> paging.map(BookDomainMapper::fromBookEntity) }

    private companion object {
        // business rule: the curated Home shelf. Lives here, not in the repo.
        const val HOME_FEED_QUERY = "subject:fiction"
    }
}
