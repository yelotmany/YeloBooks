package com.example.yelobooks.ui.utils.extenions

import org.junit.Assert.*
import org.junit.Test


class DeleteRepetitionsTest {

    @Test
    fun deleteRepetition_WhenThereIsRepetitions(){

        val categories = listOf("Fiction", "Literary", "Fiction", "Classics", "Fiction", "Biographical")
        val filteredCategories = categories.deleteRepetitions()
        assertEquals(filteredCategories.size, 4)
        assertTrue(filteredCategories.contains("Fiction"))
        assertTrue(filteredCategories.contains("Literary"))
        assertTrue(filteredCategories.contains("Classics"))
        assertTrue(filteredCategories.contains("Biographical"))
    }

    @Test
    fun keepValues_WhenThereIsNoRepetitions(){

        val categories = listOf("Fiction", "Literary", "Classics", "Biographical")
        val filteredCategories = categories.deleteRepetitions()
        assertEquals(filteredCategories.size, 4)
    }

}