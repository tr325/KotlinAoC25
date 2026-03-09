package com.tomrenner

class Day1(private val modulus: Int) {

    companion object {
        const val PART1_INPUT = "input/day1/part1.txt"
        const val PART2_INPUT = "input/day1/part2.txt"
        const val INITIAL = 50
    }

    enum class Direction(val symbol: String) {
        RIGHT("R"),
        LEFT("L");

        companion object {
            fun fromSymbol(symbol: String) = entries.first { it.symbol == symbol }
        }
    }

    fun part1(): Int = countZeroCrossings(Utils.readResource(PART1_INPUT).lines())

    fun countZeroCrossings(lines: List<String>): Int {
        var current = INITIAL;
        var count = 0
        for (line in lines) {
            val (direction, amount) = splitOnFirstChar(line)
            current = applyMove(direction, amount, current)
            if (current == 0) count++
        }
        return count
    }

    fun part2(): Int {
        // TODO
        return 0
    }

    fun splitOnFirstChar(line: String): Pair<Direction, Int> =
        Pair(Direction.fromSymbol(line.take(1)), line.drop(1).toInt())

    fun applyMove(direction: Direction, amount: Int, current: Int): Int =
        when (direction) {
            Direction.RIGHT -> (current + amount) % modulus
            Direction.LEFT -> ((current - amount) % modulus + modulus) % modulus
        }
}
