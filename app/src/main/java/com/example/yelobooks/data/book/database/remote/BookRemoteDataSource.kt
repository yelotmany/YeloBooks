package com.example.yelobooks.data.book.database.remote

import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.model.VolumesResponseEntity

/**
 * Created by Youssef El Otmany on 24/06/2026.
 */
interface BookRemoteDataSource{

    suspend fun searchVolumes(
        query: String,
        maxResults: Int = 20,
        startIndex: Int = 0,
        orderBy: String = "relevance",   // relevance | newest
        printType: String = "books",
        projection: String = "lite",
        langRestrict: String? = null,
    ): VolumesResponseEntity

    suspend fun getBook(
        id: String
    ): BookDatabaseEntity

}