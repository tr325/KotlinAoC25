package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day4Test {

    // 3x3 grid of '@': corners have 3 '@' neighbours (<=3), edges have 5, centre has 8
    private val grid3x3 = listOf("@@@", "@@@", "@@@")

    @Test
    fun countSparseSymbols() {
        // only the 4 corners qualify in the first pass
        assertEquals(4, Day4().countSparseSymbols(grid3x3))
    }

    @Test
    fun runPass() {
        // pass 1: corners marked → edges now have 3 '@' neighbours each
        // pass 2: edges marked → centre now has 0 '@' neighbours
        // pass 3: centre marked
        // pass 4: nothing left
        val day4 = Day4()
        day4.loadGrid(grid3x3)
        assertEquals(4, day4.runPass()) // corners
        assertEquals(4, day4.runPass()) // edges
        assertEquals(1, day4.runPass()) // centre
        assertEquals(0, day4.runPass()) // empty
    }

    @Test
    fun part2() {
        // multi-pass over 3x3 '@' grid: 4 + 4 + 1 = 9 (all cells eventually marked)
        val day4 = Day4()
        day4.loadGrid(grid3x3)
        var total = 0
        var count: Int
        do {
            count = day4.runPass()
            total += count
        } while (count > 0)
        assertEquals(9, total)
    }
}
