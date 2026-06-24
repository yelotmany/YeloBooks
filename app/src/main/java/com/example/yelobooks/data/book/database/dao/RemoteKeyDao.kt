package com.example.yelobooks.data.book.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity

@Dao
interface RemoteKeyDao {

    @Query("SELECT nextStartIndex FROM remote_keys WHERE query = :query")
    suspend fun nextStartIndex(query: String): Int?

    @Upsert
    suspend fun upsert(key: RemoteKeyDatabaseEntity)

    @Query("DELETE FROM remote_keys WHERE query = :query")
    suspend fun clear(query: String)
}
