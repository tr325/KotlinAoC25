package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day1Test {

    @Test
    fun part1() {
        // R3: 3, L3: 0 (*), R5: 5, L5: 0 (*), R1: 1 -> 2 times back to 0
        assertEquals(2, Day1(modulus = 10).countZeroCrossings(listOf("R3", "L3", "R5", "L5", "R1")))
    }

    @Test
    fun part2() {
        assertEquals(0, Day1(modulus = 1).part2())
    }

    @Test
    fun splitOnFirstChar() {
        val result = Day1(modulus = 1).splitOnFirstChar("R42")
        assertEquals(Pair(Day1.Direction.RIGHT, 42), result)
    }

    @Test
    fun applyMoveRight() {
        val day1 = Day1(modulus = 10)
        assertEquals(7, day1.applyMove(Day1.Direction.RIGHT, 4, 3))
    }

    @Test
    fun applyMoveRightWraps() {
        val day1 = Day1(modulus = 10)
        assertEquals(1, day1.applyMove(Day1.Direction.RIGHT, 8, 3))
    }

    @Test
    fun applyMoveLeft() {
        val day1 = Day1(modulus = 10)
        assertEquals(1, day1.applyMove(Day1.Direction.LEFT, 2, 3))
    }

    @Test
    fun applyMoveLeftWraps() {
        val day1 = Day1(modulus = 10)
        assertEquals(8, day1.applyMove(Day1.Direction.LEFT, 5, 3))
    }
}
