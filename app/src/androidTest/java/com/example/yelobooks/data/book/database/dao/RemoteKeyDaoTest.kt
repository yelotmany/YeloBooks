package com.example.yelobooks.data.book.database.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.data.book.database.local.YeloDatabase
import com.example.yelobooks.data.book.database.model.RemoteKeyDatabaseEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * Created by Youssef El Otmany on 24/06/2026.
 */
@RunWith(AndroidJUnit4::class)   // instrumented: runs on device/emulator
class RemoteKeyDaoTest {

    private lateinit var db: YeloDatabase
    private lateinit var dao: RemoteKeyDao

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            YeloDatabase::class.java,
        ).allowMainThreadQueries().build()
        dao = db.remoteKeyDao()
    }

    @After
    fun teardown() = db.close()

    @Test
    fun nextStartIndex_returnsNull_whenNoRowStored() = runTest {
        assertNull(dao.nextStartIndex("subject:fiction"))
    }

    @Test
    fun upsert_thenNextStartIndex_returnsStoredValue() = runTest {
        dao.upsert(RemoteKeyDatabaseEntity(query = "subject:fiction", nextStartIndex = 20))
        assertEquals(20, dao.nextStartIndex("subject:fiction"))
    }

    @Test
    fun upsert_replacesPriorValue_forSameQuery() = runTest {
        dao.upsert(RemoteKeyDatabaseEntity(query = "subject:fiction", nextStartIndex = 20))
        dao.upsert(RemoteKeyDatabaseEntity(query = "subject:fiction", nextStartIndex = 40))
        assertEquals(40, dao.nextStartIndex("subject:fiction"))
    }

    @Test
    fun clear_removesRow_forQuery() = runTest {
        dao.upsert(RemoteKeyDatabaseEntity(query = "subject:fiction", nextStartIndex = 20))
        dao.clear("subject:fiction")
        assertNull(dao.nextStartIndex("subject:fiction"))
    }

    @Test
    fun keysAreScopedPerQuery() = runTest {
        dao.upsert(RemoteKeyDatabaseEntity(query = "subject:fiction", nextStartIndex = 20))
        dao.upsert(RemoteKeyDatabaseEntity(query = "subject:history", nextStartIndex = 40))

        assertEquals(20, dao.nextStartIndex("subject:fiction"))
        assertEquals(40, dao.nextStartIndex("subject:history"))
    }
}
