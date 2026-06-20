package com.example.yelobooks.domain.home.interactor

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
    fun homeFeed(): Flow<List<BookModel>>
    suspend fun refresh(): Result<Unit>
}

class HomeInteractorImpl @Inject constructor(
    private val repository: BookRepository,
) : HomeInteractor {

    override fun homeFeed(): Flow<List<BookModel>> = repository.observeHomeFeed().map {
        entities -> entities.map (BookDomainMapper::fromBookEntity )
    }

    override suspend fun refresh(): Result<Unit> =
        repository.refreshHomeFeed(query = HOME_FEED_QUERY)

    private companion object {
        // business rule: the curated Home shelf. Lives here, not in the repo.
        const val HOME_FEED_QUERY = "subject:fiction"
    }
}