package com.example.yelobooks.data.book.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Per-shelf offset bookmark for the Paging RemoteMediator.
 * [nextStartIndex] is null once the end of pagination has been reached.
 */
@Entity(tableName = "remote_keys")
data class RemoteKeyDatabaseEntity(
    @PrimaryKey val query: String,
    val nextStartIndex: Int?,
)
