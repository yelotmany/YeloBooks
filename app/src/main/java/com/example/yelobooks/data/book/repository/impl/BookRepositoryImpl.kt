package com.example.yelobooks.data.book.repository.impl

import com.example.yelobooks.data.book.database.local.BookLocalDataSource
import com.example.yelobooks.data.book.database.mapper.BookDatabaseMapper
import com.example.yelobooks.data.book.database.remote.BooksApi
import com.example.yelobooks.data.book.mapper.BookDataMapper
import com.example.yelobooks.data.book.repository.BookRepository
import com.example.yelobooks.data.book.model.BookEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */
class BookRepositoryImpl @Inject constructor(
    private val api: BooksApi,
    private val database: BookLocalDataSource,
    private val mapper: BookDatabaseMapper,
    private val ioDispatcher: CoroutineDispatcher,
) : BookRepository {

    override fun observeHomeFeed(): Flow<List<BookEntity>> =
        database.observeBooks().map { rows -> rows.map(BookDataMapper::fromBookDatabaseEntity) }

    override suspend fun refreshHomeFeed(query: String): Result<Unit> =
        withContext(ioDispatcher) {
            runCatching {
                val response = api.searchVolumes(query = query)
                val entities =
                    response.items.orEmpty().map { mapper.fromVolumeDto(it) }
                database.saveDataInLocal(entities)
            }
        }
}