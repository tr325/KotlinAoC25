package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day3Test {

    @Test
    fun part1() {
        assertEquals(0L, Day3().part1())
    }

    @Test
    fun part2() {
        assertEquals(0L, Day3().part2())
    }

    @Test
    fun largestDigit() {
        assertEquals(9, Day3().largestDigit("394872918"))
        assertEquals(1, Day3().largestDigit("111"))
        assertEquals(5, Day3().largestDigit("5"))
    }
}
