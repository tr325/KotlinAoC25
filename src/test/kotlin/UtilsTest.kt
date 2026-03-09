package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class UtilsTest {

    @Test
    fun readLinesReturnsNonEmptyList() {
        val result = Utils.readLines("input/test.txt")
        assertNotNull(result)
    }

    @Test
    fun readLinesSecondLine() {
        val secondLine = Utils.readLines("input/test.txt")[1]
        assertEquals("test input line 2", secondLine)
    }
}
