package com.tomrenner

class Day3 {

    companion object {
        const val INPUT = "input/day3/input.txt"
    }

    fun part1(): Int = findTotalJoltage(Utils.readLines(INPUT))

    fun part2(): Long = findTotalOverrideJoltage(Utils.readLines(INPUT))

    fun findTotalOverrideJoltage(lines: List<String>): Long =
        lines.sumOf { largestTwelveDigitNumber(it) }

    fun findTotalJoltage(lines: List<String>): Int =
        lines.sumOf { largestTwoDigitNumber(it) }

    fun largestTwoDigitNumber(s: String): Int {
        val firstIndex = s.dropLast(1).indices.maxBy { s[it].digitToInt() }
        val firstDigit = s[firstIndex].digitToInt()
        val secondDigit = largestDigit(s.drop(firstIndex + 1))
        return "$firstDigit$secondDigit".toInt()
    }

    fun largestTwelveDigitNumber(s: String): Long {
        val digits = StringBuilder()
        var start = 0
        for (k in 1..12) {
            val end = s.length - (12 - k)
            val maxIdx = (start until end).maxBy { s[it].digitToInt() }
            digits.append(s[maxIdx])
            start = maxIdx + 1
        }
        return digits.toString().toLong()
    }

    fun largestDigit(s: String): Int = s.maxOf { it.digitToInt() }
}
