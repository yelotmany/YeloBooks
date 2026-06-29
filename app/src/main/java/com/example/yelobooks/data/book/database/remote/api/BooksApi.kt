package com.example.yelobooks.data.book.database.remote.api

import com.example.yelobooks.data.book.database.model.VolumeDto
import com.example.yelobooks.data.book.database.model.VolumesResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */
interface BooksApi {
    @GET("volumes")
    suspend fun searchVolumes(
        @Query("q") query: String,
        @Query("maxResults") maxResults: Int = 20,
        @Query("startIndex") startIndex: Int = 0,
        @Query("orderBy") orderBy: String = "relevance",   // relevance | newest
        @Query("printType") printType: String = "books",
        @Query("projection") projection: String = "lite",
        @Query("langRestrict") langRestrict: String? = null,
    ): VolumesResponseDto

    @GET("volumes/{volumeId}")
    suspend fun getVolume(
        @Path("volumeId") bookId: String,
        @Query("projection") projection: String = "full",
    ): VolumeDto
}