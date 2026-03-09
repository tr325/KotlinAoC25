package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day1Test {

    @Test
    fun part1() {
        // R3: 3, L3: 0 (*), R5: 5, L5: 0 (*), R1: 1 -> 2 times back to 0
        assertEquals(2, Day1(modulus = 10).countZeroIntermediateResults(listOf("R3", "L3", "R5", "L5", "R1")))
    }

    @Test
    fun part2() {
        // INITIAL=50, modulus=100: R50 -> current=0 (1 crossing), L100 -> current=0 (1 crossing)
        assertEquals(2, Day1(modulus = 100).countZeroCrossings(listOf("R50", "L100")))
    }

    @Test
    fun splitOnFirstChar() {
        val day1 = Day1(modulus = 10)
        assertEquals(Pair(Day1.Direction.RIGHT, 42), day1.splitOnFirstChar("R42"))
        assertEquals(Pair(Day1.Direction.LEFT, 7), day1.splitOnFirstChar("L7"))
    }

    @Test
    fun applyMove() {
        val day1 = Day1(modulus = 10)
        assertEquals(7, day1.applyMove(Pair(Day1.Direction.RIGHT, 4), 3))
        assertEquals(1, day1.applyMove(Pair(Day1.Direction.RIGHT, 8), 3)) // wraps
        assertEquals(1, day1.applyMove(Pair(Day1.Direction.LEFT, 2), 3))
        assertEquals(8, day1.applyMove(Pair(Day1.Direction.LEFT, 5), 3))  // wraps
    }

    @Test
    fun crossingsFromMove() {
        val day1 = Day1(modulus = 10)
        assertEquals(0, day1.crossingsFromMove(Pair(Day1.Direction.RIGHT, 4), 3))  // doesn't reach 0
        assertEquals(1, day1.crossingsFromMove(Pair(Day1.Direction.RIGHT, 7), 3))  // hits 0 once
        assertEquals(2, day1.crossingsFromMove(Pair(Day1.Direction.RIGHT, 17), 3)) // hits 0 twice
        assertEquals(0, day1.crossingsFromMove(Pair(Day1.Direction.LEFT, 2), 3))   // doesn't reach 0
        assertEquals(1, day1.crossingsFromMove(Pair(Day1.Direction.LEFT, 3), 3))   // hits 0 once
        assertEquals(2, day1.crossingsFromMove(Pair(Day1.Direction.LEFT, 13), 3))  // hits 0 twice
        assertEquals(1, day1.crossingsFromMove(Pair(Day1.Direction.RIGHT, 10), 0)) // from 0, full modulus away
        assertEquals(0, day1.crossingsFromMove(Pair(Day1.Direction.RIGHT, 9), 0))  // from 0, just short
    }
}
