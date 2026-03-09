package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day2Test {

    @Test
    fun part1() {
        assertEquals(0, Day2().part1())
    }

    @Test
    fun part2() {
        assertEquals(0, Day2().part2())
    }

    @Test
    fun parseRanges() {
        assertEquals(listOf(listOf(1, 2), listOf(3, 4, 5), listOf(6)), Day2().parseRanges("1-2,3-5,6-6"))
    }
}
