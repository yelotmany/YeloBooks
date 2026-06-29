package com.example.yelobooks.ui.utils.extenions

import com.example.yelobooks.ui.utils.extenions.roundTo
import junit.framework.TestCase.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class RoundToTest {


    @Test
    fun roundToTest_oneDecimalLower(){

        val number = 1.22234
        val result = number.roundTo(1)

        assertEquals(1.2, result)
    }

    @Test
    fun roundToTest_oneDecimalHigher(){

        val number = 1.79123
        val result = number.roundTo(1)

        assertEquals(1.8, result)
    }

    @Test
    fun roundToTest_twoDecimalLower(){

        val number = 1.22234
        val result = number.roundTo(2)

        assertEquals(1.22, result)
    }

    @Test
    fun roundToTest_twoDecimalHigher(){

        val number = 1.29934
        val result = number.roundTo(2)

        assertEquals(1.30, result)
    }
}