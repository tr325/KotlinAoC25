package com.tomrenner

class Day1(private val input: String, private val modulus: Int) {

    enum class Direction(val symbol: String) {
        RIGHT("R"),
        LEFT("L");

        companion object {
            fun fromSymbol(symbol: String) = entries.first { it.symbol == symbol }
        }
    }

    fun part1(): Int {
        return modulus
    }

    fun part2(): Int {
        // TODO
        return 0
    }

    fun splitOnFirstChar(line: String): Pair<Direction, Int> =
        Pair(Direction.fromSymbol(line.take(1)), line.drop(1).toInt())
}
