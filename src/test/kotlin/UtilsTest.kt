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

    @Test
    fun gridSize() {
        // grid_test.txt is 3 wide, 3 tall
        assertEquals(Pair(3, 3), Utils.gridSize("input/grid_test.txt"))
    }

    @Test
    fun buildNeighbours() {
        // grid:  abc
        //        def
        //        ghi
        val n = Utils.buildNeighbours("input/grid_test.txt")

        // corner (0,0)='a': neighbours are b,d,e
        assertEquals(setOf('b', 'd', 'e'), n[0][0].toSet())

        // centre (1,1)='e': all 8 neighbours
        assertEquals(setOf('a', 'b', 'c', 'd', 'f', 'g', 'h', 'i'), n[1][1].toSet())

        // edge (1,0)='b': neighbours are a,c,d,e,f
        assertEquals(setOf('a', 'c', 'd', 'e', 'f'), n[1][0].toSet())
    }
}
