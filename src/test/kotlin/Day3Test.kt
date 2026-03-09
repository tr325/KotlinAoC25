package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day3Test {

    @Test
    fun part1() {
        // 123 -> 23, 8129 -> 89, 9128 -> 98; sum = 210
        assertEquals(210, Day3().findTotalJoltage(listOf("123", "8129", "9128")))
    }

    @Test
    fun part2() {
        // "1911111111111" -> 911111111111; sum of one line
        assertEquals(911111111111L, Day3().findTotalOverrideJoltage(listOf("1911111111111")))
    }

    @Test
    fun largestTwoDigitNumber() {
        assertEquals(99, Day3().largestTwoDigitNumber("394872918")) // largest at index 1, suffix "4872918" -> 9
        assertEquals(23, Day3().largestTwoDigitNumber("123"))       // largest at index 1, suffix "3" -> 3
        assertEquals(89, Day3().largestTwoDigitNumber("8129"))      // largest at index 0, suffix "129" -> 9
        assertEquals(98, Day3().largestTwoDigitNumber("9128"))      // largest at index 0, suffix "128" -> 8
        assertEquals(93, Day3().largestTwoDigitNumber("8923"))      // largest at index 1, suffix "23" -> 3 (not 9)
    }

    @Test
    fun largestTwelveDigitNumber() {
        // "1911111111111" (13 chars): picks 9 at index 1, then 11 forced 1s -> 911111111111
        assertEquals(911111111111L, Day3().largestTwelveDigitNumber("1911111111111"))
        // all nines -> 999999999999
        assertEquals(999999999999L, Day3().largestTwelveDigitNumber("9999999999999"))
    }

    @Test
    fun largestDigit() {
        assertEquals(9, Day3().largestDigit("394872918"))
        assertEquals(1, Day3().largestDigit("111"))
        assertEquals(5, Day3().largestDigit("5"))
    }
}
