package com.example.yelobooks.data.book.repository.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.example.yelobooks.data.book.database.local.BookLocalDataSource
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity
import com.example.yelobooks.data.book.database.remote.BookRemoteDataSource
import retrofit2.HttpException
import java.io.IOException

/**
 * Offset, forward-only RemoteMediator for the curated discovery shelf.
 */
@OptIn(ExperimentalPagingApi::class)
class DiscoveryRemoteMediator(
    private val query: String,
    private val remoteDataSource: BookRemoteDataSource,
    private val localDataSource: BookLocalDataSource,
) : RemoteMediator<Int, BookDatabaseEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, BookDatabaseEntity>,
    ): MediatorResult {
        val startIndex = when (loadType) {
            LoadType.REFRESH -> 0
            // A discovery shelf only grows forward; there is nothing to prepend above startIndex 0.
            LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
            LoadType.APPEND -> localDataSource.nextStartIndex(query)
                ?: return MediatorResult.Success(endOfPaginationReached = true)
        }

        return try {

            val response = remoteDataSource.searchVolumes(
                query = query,
                startIndex = startIndex,
                maxResults = state.config.pageSize,
            )

            val books = response.books

            val endReached = books.isEmpty() || (startIndex + books.size) >= response.totalItems

            val remoteKey = RemoteKeyDatabaseEntity(
                query = query,
                nextStartIndex = if (endReached) null else startIndex + books.size,
            )

            localDataSource.saveDataInLocal(
                books = books,
                remoteKey = remoteKey,
                isClearDataRequired = loadType == LoadType.REFRESH
            )

            MediatorResult.Success(endOfPaginationReached = endReached)
        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: HttpException) {
            MediatorResult.Error(e)
        }
    }
}
