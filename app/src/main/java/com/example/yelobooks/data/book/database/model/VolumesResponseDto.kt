package com.example.yelobooks.data.book.database.model

import kotlinx.serialization.Serializable

/**
 * Created by Youssef El Otmany on 18/06/2026.
 */

@Serializable
data class VolumesResponseDto(
    // totalItems is a Google estimate — use it only as an end heuristic, never for placeholders.
    val totalItems: Int = 0,
    val items: List<VolumeDto>? = null,   // absent on totalItems:0 — orEmpty() handles it
)

@Serializable
data class VolumeDto(
    val id: String,
    val volumeInfo: VolumeInfoDto? = null,
    val accessInfo: AccessInfoDto? = null,
    val saleInfo: SaleInfoDto? = null,
)

@Serializable
data class VolumeInfoDto(
    val title: String? = null,
    val subtitle: String? = null,
    val authors: List<String>? = null,
    val publisher: String? = null,
    val publishedDate: String? = null,
    val description: String? = null,
    val industryIdentifiers: List<IndustryIdentifierDto>? = null,
    val pageCount: Int? = null,
    val categories: List<String>? = null,
    val averageRating: Double? = null,
    val ratingsCount: Int? = null,
    val language: String? = null,
    val imageLinks: ImageLinksDto? = null,
    val previewLink: String? = null,
    val infoLink: String? = null,
)

@Serializable
data class ImageLinksDto(val smallThumbnail: String? = null, val thumbnail: String? = null)
@Serializable
data class IndustryIdentifierDto(val type: String? = null, val identifier: String? = null)
@Serializable
data class AccessInfoDto(val viewability: String? = null, val accessViewStatus: String? = null)
@Serializable
data class SaleInfoDto(val country: String? = null, val saleability: String? = null, val buyLink: String? = null)