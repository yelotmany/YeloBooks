package com.example.yelobooks.domain.book.interactor

import androidx.paging.PagingData
import androidx.paging.map
import com.example.yelobooks.data.book.repository.BookRepository
import com.example.yelobooks.domain.book.model.BookModel
import com.example.yelobooks.domain.book.mapper.BookDomainMapper
import com.example.yelobooks.domain.book.model.FullBookModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */

interface BookInteractor {
    fun discoveryFeed(): Flow<PagingData<BookModel>>

    fun getBook(id: String): Flow<FullBookModel>
}

private const val HOME_FEED_QUERY = "subject:fiction"

class BookInteractorImpl @Inject constructor(
    private val repository: BookRepository,
) : BookInteractor {

    override fun discoveryFeed(): Flow<PagingData<BookModel>> =
        repository.discoveryFeed(HOME_FEED_QUERY)
            .map { paging -> paging.map(BookDomainMapper::fromBookEntity) }

    override fun getBook(id: String): Flow<FullBookModel> =
        repository.getBook(id = id).map(BookDomainMapper::fromFullBookEntity)


}
