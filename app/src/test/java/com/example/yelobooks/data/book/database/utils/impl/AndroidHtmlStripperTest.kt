package com.example.yelobooks.data.book.database.utils.impl

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.yelobooks.data.book.database.mapper.BookDatabaseMapper
import com.example.yelobooks.data.book.database.model.VolumeDto
import com.example.yelobooks.data.book.database.model.VolumeInfoDto
import junit.framework.TestCase
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AndroidHtmlStripperTest {

    lateinit var mapper: BookDatabaseMapper

    @Before
    fun setup(){
        mapper = BookDatabaseMapper(AndroidHtmlStripper())
    }


    @Test
    fun fromVolumeDto_stripsHtmlFromDescription() {
        val entity = mapper.fromVolumeDto(
            VolumeDto(
                id = "id1",
                volumeInfo = VolumeInfoDto(description = "<b>Epic</b> tale"),
            ),
        )
        TestCase.assertEquals("Epic tale", entity.description)
    }
}