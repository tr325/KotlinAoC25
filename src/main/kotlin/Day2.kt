package com.tomrenner

class Day2 {

    companion object {
        const val INPUT = "input/day2/input.txt"
    }

    fun part1(): Int {
        // TODO
        return 0
    }

    fun part2(): Int {
        // TODO
        return 0
    }

    fun parseRanges(line: String): List<List<Int>> =
        line.split(",").map { token ->
            val (a, b) = token.split("-")
            (a.toInt()..b.toInt()).toList()
        }
}
