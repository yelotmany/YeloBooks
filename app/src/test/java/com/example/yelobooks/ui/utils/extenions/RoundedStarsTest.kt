package com.example.yelobooks.ui.utils.extenions

import com.example.yelobooks.ui.utils.extenions.roundedStars
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class RoundedStarsTest {

    @Test
    fun getRestant_RestantZero() {

        val value = 4.0
        val result = value.roundedStars()
        assertEquals("0 restant returns the same value", value, result, 0.0001)
    }

    @Test
    fun getRestant_RestantRoundToHalf() {

        val value = 4.19
        val result = value.roundedStars()
        assertEquals( "Less than 0.2 restant returns 0", 4.0, result, 0.0001)
    }

    @Test
    fun getRestant_RestantRoundToZero() {

        val value = 1.2
        val result = value.roundedStars()
        assertEquals("from 0.2 restant turns 0.5",1.5, result, 0.0001)
    }

    @Test
    fun getRestant_RestantRoundHalf() {

        val value = 4.7
        val result = value.roundedStars()
       assertEquals("less than 0.8 restant turns 0.5", 4.5, result, 0.0001)
    }

    @Test
    fun getRestant_RestantRoundToOne() {

        val value = 4.8
        val result = value.roundedStars()
       assertEquals("restant from 0.8 returns +1", 5.0, result, 0.0001)
    }

}