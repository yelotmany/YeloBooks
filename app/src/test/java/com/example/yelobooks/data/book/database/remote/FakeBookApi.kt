package com.example.yelobooks.data.book.database.remote

import com.example.yelobooks.data.book.database.model.VolumeDto
import com.example.yelobooks.data.book.database.model.VolumesResponseDto

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
class FakeBooksApi : BooksApi {
    var response: VolumesResponseDto = VolumesResponseDto()
    var error: Throwable? = null

    override suspend fun searchVolumes(
        query: String, maxResults: Int, startIndex: Int, orderBy: String,
        printType: String, projection: String, langRestrict: String?,
    ): VolumesResponseDto {
        error?.let { throw it }
        return response
    }

    override suspend fun getVolume(volumeId: String, projection: String): VolumeDto =
        error?.let { throw it } ?: VolumeDto(id = volumeId)
}