package com.example.yelobooks.ui.navigation

import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class MainNavDestinationTest {

    private val kTabNumber = 5

    @Test
    fun testRoutesAreDistinct_Success(){
        val routes = MainNavDestination.entries.map { it.route }
        // assert that are not repeated
        assertEquals(routes.size, routes.toSet().size)
        assertEquals(routes.size, kTabNumber)
    }

    @Test
    fun testLabelsAreDistinct_Success(){
        val labels = MainNavDestination.entries.map { it.label }
        // assert that are not repeated
        assertEquals(labels.size, labels.toSet().size)
        assertEquals(labels.size, kTabNumber)
    }

    @Test
    fun testContentDescriptionAreDistinct_Success(){
        val contentDescription = MainNavDestination.entries.map { it.contentDescription }
        // assert that are not repeated
        assertEquals(contentDescription.size, contentDescription.toSet().size)
        assertEquals(contentDescription.size, kTabNumber)
    }

}