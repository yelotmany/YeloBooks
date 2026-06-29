package com.example.yelobooks.data.book.database.mapper

import com.example.yelobooks.data.book.database.model.VolumeDto
import com.example.yelobooks.data.book.database.model.BookDatabaseEntity
import com.example.yelobooks.data.book.database.utils.HtmlStripper
import com.example.yelobooks.data.book.model.FullBookEntity
import javax.inject.Inject

class BookDatabaseMapper @Inject constructor(
    private val htmlStripper: HtmlStripper
) {

    fun fromVolumeDto(
        volumeDto: VolumeDto,
    ): BookDatabaseEntity {
        val info = volumeDto.volumeInfo
        return BookDatabaseEntity(
            id = volumeDto.id,
            title = info?.title.orEmpty(),
            subtitle = info?.subtitle,
            authors = info?.authors?.joinToString(", ").orEmpty(),
            publisher = info?.publisher,
            publishedDate = info?.publishedDate,
            description = htmlStripper.strip(info?.description),
            isbn13 = info?.industryIdentifiers?.firstOrNull { it.type == "ISBN_13" }?.identifier,
            pageCount = info?.pageCount,
            categories = info?.categories?.joinToString(", ").orEmpty(),
            averageRating = info?.averageRating,     // stays null when absent
            ratingsCount = info?.ratingsCount,
            language = info?.language,
            thumbnailUrl = (info?.imageLinks?.thumbnail
                ?: info?.imageLinks?.smallThumbnail)?.cleanCover(),
            previewLink = info?.previewLink,
            infoLink = info?.infoLink,
            buyLink = volumeDto.saleInfo?.buyLink,
            viewability = volumeDto.accessInfo?.viewability,           // null on lite, filled on detail
            accessViewStatus = volumeDto.accessInfo?.accessViewStatus,
            isForSale = volumeDto.saleInfo?.saleability == "FOR_SALE",
            // local-only fields fall to their entity defaults; upsert protects them
        )
    }

    private fun String.cleanCover() = replace("http://", "https://").replace("&edge=curl", "")
}



