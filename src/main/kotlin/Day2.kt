package com.tomrenner

class Day2 {

    companion object {
        const val INPUT = "input/day2/input.txt"
    }

    fun part1(): Long =
        findWithRepeatedSubstrings(Utils.readLines(INPUT).flatMap { parseRanges(it) }).sum()

    fun part2(): Long =
        findWithAnyRepetition(Utils.readLines(INPUT).flatMap { parseRanges(it) }).sum()

    fun findWithRepeatedSubstrings(numbers: List<Long>): Set<Long> =
        numbers.filter { hasRepeatedSubstring(it) }.toSet()

    fun findWithAnyRepetition(numbers: List<Long>): Set<Long> =
        numbers.filter { hasAnyRepetition(it) }.toSet()

    private fun hasRepeatedSubstring(n: Long): Boolean {
        val s = n.toString()
        if (s.length % 2 != 0) return false
        val half = s.length / 2
        return s.substring(0, half) == s.substring(half)
    }

    private fun hasAnyRepetition(n: Long): Boolean {
        val s = n.toString()
        for (len in 1..s.length / 2) {
            if (s.length % len != 0) continue
            val unit = s.substring(0, len)
            if (unit.repeat(s.length / len) == s) return true
        }
        return false
    }

    fun parseRanges(line: String): List<Long> =
        line.split(",").flatMap { token ->
            val (a, b) = token.split("-")
            (a.toLong()..b.toLong()).toList()
        }
}
