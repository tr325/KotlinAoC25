package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day1Test {

    @Test
    fun part1() {
        val input = ""
        assertEquals(1, Day1(input, modulus = 1).part1())
    }

    @Test
    fun part2() {
        val input = ""
        assertEquals(0, Day1(input, modulus = 1).part2())
    }

    @Test
    fun splitOnFirstChar() {
        val result = Day1("", modulus = 1).splitOnFirstChar("R42")
        assertEquals(Pair(Day1.Direction.RIGHT, 42), result)
    }
}
