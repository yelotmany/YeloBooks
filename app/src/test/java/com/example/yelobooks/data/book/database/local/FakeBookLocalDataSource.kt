package com.example.yelobooks.data.book.database.local

import androidx.paging.PagingSource
import androidx.paging.testing.asPagingSourceFactory
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher

/**
 * Created by Youssef El Otmany on 24/06/2026.
 *
 */
@OptIn(ExperimentalCoroutinesApi::class)
class FakeBookLocalDataSource : BookLocalDataSource {

    /*
    * Books live in a StateFlow, not a plain list/map: asPagingSourceFactory only invalidates the
    * previously vended PagingSource on a new flow emission, so every write must go through
    * booksFlow.value for Paging to ever see updated data — mirroring what Room's
    * InvalidationTracker does for the real BookDao-backed PagingSource.
     */
    val booksFlow = MutableStateFlow<List<BookDatabaseEntity>>(emptyList())
    val remoteKeysData = mutableMapOf<String, RemoteKeyDatabaseEntity>()

    override suspend fun nextStartIndex(query: String): Int? = remoteKeysData[query]?.nextStartIndex

    override suspend fun saveDataInLocal(
        books: List<BookDatabaseEntity>,
        remoteKey: RemoteKeyDatabaseEntity,
        isClearDataRequired: Boolean
    ) {
        if (isClearDataRequired) {
            remoteKeysData.clear()
        }

        val merged =
            (if (isClearDataRequired) emptyMap() else booksFlow.value.associateBy { it.id })
                .toMutableMap()
        books.forEach { merged[it.id] = it }
        booksFlow.value = merged.values.toList()

        remoteKeysData[remoteKey.query] = remoteKey
    }

    override fun pagingSource(): PagingSource<Int, BookDatabaseEntity> =
        booksFlow.asPagingSourceFactory(CoroutineScope(UnconfinedTestDispatcher()))()

    override suspend fun getBook(id: String): Flow<BookDatabaseEntity> {
        TODO("Not yet implemented")
    }

    override suspend fun saveFullBookData(book: BookDatabaseEntity) {
        TODO("Not yet implemented")
    }
}