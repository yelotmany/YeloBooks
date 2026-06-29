package com.example.yelobooks.data.book.repository.impl

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.yelobooks.data.book.database.local.BookLocalDataSource
import com.example.yelobooks.data.book.database.remote.BookRemoteDataSource
import com.example.yelobooks.data.book.mapper.BookDataMapper
import com.example.yelobooks.data.book.model.BookEntity
import com.example.yelobooks.data.book.model.FullBookEntity
import com.example.yelobooks.data.book.repository.BookRepository
import com.example.yelobooks.data.book.paging.DiscoveryRemoteMediator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */

private const val PAGE_SIZE = 20
private const val INITIAL_LOAD_SIZE = 40
private const val PREFETCH_DISTANCE = 6

@OptIn(ExperimentalPagingApi::class)
class BookRepositoryImpl @Inject constructor(
    private val remoteDataSource: BookRemoteDataSource,
    private val localDataSource: BookLocalDataSource,
) : BookRepository {

    override fun discoveryFeed(query: String): Flow<PagingData<BookEntity>> =
        Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                initialLoadSize = INITIAL_LOAD_SIZE,   // 40, not the 3×pageSize default (Google caps maxResults at 40)
                prefetchDistance = PREFETCH_DISTANCE,
                enablePlaceholders = false,            // totalItems is an estimate — can't size placeholders
            ),
            remoteMediator = DiscoveryRemoteMediator(query, remoteDataSource, localDataSource),
            pagingSourceFactory = { localDataSource.pagingSource() },
        ).flow.map { paging -> paging.map(BookDataMapper::fromBookDatabaseEntity) }

    override fun getBook(id: String): Flow<FullBookEntity> = flow{

        localDataSource.getBook(id).collect { book ->

            val result = BookDataMapper.fullBookDataFromDataEntity(book)
            emit(result)

            if (!book.isDetailLoaded){
                val remoteFullBookData = remoteDataSource.getBook(id = id)
                localDataSource.saveFullBookData(remoteFullBookData.copy(isDetailLoaded = true))
            }
        }
    }
}
