package com.tomrenner

import kotlin.test.Test
import kotlin.test.assertEquals

class Day2Test {

    @Test
    fun part1() {
        // 11 + 123123 + 1212 = 124346; 123 and 456 have no repeated substrings
        val lines = listOf("11-11", "123-123", "123123-123123", "456-456", "1212-1212")
        assertEquals(124346L, Day2().findWithRepeatedSubstrings(lines.flatMap { Day2().parseRanges(it) }).sum())
    }

    @Test
    fun part2() {
        // 11 + 111 + 1212 = 1334; 123 and 456 have no repetition pattern
        val lines = listOf("11-11", "111-111", "123-123", "456-456", "1212-1212")
        assertEquals(1334L, Day2().findWithAnyRepetition(lines.flatMap { Day2().parseRanges(it) }).sum())
    }

    @Test
    fun parseRanges() {
        assertEquals(listOf(1L, 2L, 3L, 4L, 5L, 6L), Day2().parseRanges("1-2,3-5,6-6"))
    }

    @Test
    fun findWithRepeatedSubstrings() {
        val input = listOf(11L, 123L, 123123L, 456L, 1212L, 11L, 4547L)
        assertEquals(setOf(11L, 123123L, 1212L), Day2().findWithRepeatedSubstrings(input))
    }

    @Test
    fun findWithAnyRepetition() {
        // 121212 = "12" repeated 3 times; 111 = "1" x3; 123456 has no repetition
        val input = listOf(121212L, 111L, 123456L, 1212L)
        assertEquals(setOf(121212L, 111L, 1212L), Day2().findWithAnyRepetition(input))
    }
}
