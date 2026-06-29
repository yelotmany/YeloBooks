package com.example.yelobooks.data.book.database.remote.impl

import com.example.yelobooks.data.book.database.mapper.BookDatabaseMapper
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.VolumesResponseEntity
import com.example.yelobooks.data.book.database.remote.api.BooksApi
import com.example.yelobooks.data.book.database.remote.BookRemoteDataSource
import javax.inject.Inject

/**
 * Created by Youssef El Otmany on 24/06/2026.
 */
class RemoteDataSourceImpl @Inject constructor(
    private val api: BooksApi,
    private val mapper: BookDatabaseMapper,
) : BookRemoteDataSource {

    override suspend fun searchVolumes(
        query: String,
        maxResults: Int,
        startIndex: Int,
        orderBy: String,
        printType: String,
        projection: String,
        langRestrict: String?,
    ): VolumesResponseEntity {

        val result = api.searchVolumes(
            query = query,
            maxResults = maxResults,
            startIndex = startIndex,
            orderBy = orderBy,
            printType = printType,
            projection = projection,
            langRestrict = langRestrict
        )

        val books = result.items.orEmpty().map(mapper::fromVolumeDto)
        return VolumesResponseEntity(totalItems = result.totalItems, books = books)
    }

    override suspend fun getBook(id: String): BookDatabaseEntity {
        val volumeDto = api.getVolume(bookId = id)
        return mapper.fromVolumeDto(volumeDto)
    }
}