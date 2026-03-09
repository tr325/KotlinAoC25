package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day4Test {

    @Test
    fun part1() {
        // 3x3 grid of '@': corners have exactly 3 '@' neighbours (<=3), edges have 5, centre has 8
        // only the 4 corners count
        val lines = listOf("@@@", "@@@", "@@@")
        assertEquals(4, Day4().countSparseSymbols(lines))
    }

    @Test
    fun part2() {
        assertEquals(0, Day4().part2())
    }
}
