package com.example.yelobooks.data.book.database.remote

import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.VolumesResponseEntity

/**
 * Created by Youssef El Otmany on 24/06/2026.
 */
class FakeBookRemoteDataSource : BookRemoteDataSource {
    var response: VolumesResponseEntity = VolumesResponseEntity(totalItems = 0, books = emptyList())
    var error: Throwable? = null

    override suspend fun searchVolumes(
        query: String, maxResults: Int, startIndex: Int, orderBy: String,
        printType: String, projection: String, langRestrict: String?,
    ): VolumesResponseEntity {
        error?.let { throw it }
        return response
    }

    override suspend fun getBook(id: String): BookDatabaseEntity {
        TODO("Not yet implemented")
    }
}
