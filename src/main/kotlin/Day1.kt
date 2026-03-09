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

    fun part1(): Int = countZeroIntermediateResults(Utils.readResource(PART1_INPUT).lines())

    fun part2(): Int {
        // TODO
        return 0
    }

    fun countZeroIntermediateResults(lines: List<String>): Int {
        var current = INITIAL;
        var count = 0
        for (line in lines) {
            val (direction, amount) = splitOnFirstChar(line)
            current = applyMove(direction, amount, current)
            if (current == 0) count++
        }
        return count
    }

    fun countZeroCrossings(lines: List<String>): Int {
        var current = INITIAL
        var count = 0
        var crossings = 0
        for (line in lines) {
            val (direction, amount) = splitOnFirstChar(line)
            crossings = crossings + crossingsFromMove(direction, amount, current)
            current = applyMove(direction, amount, current)
        }
        return crossings
    }

    fun crossingsFromMove(direction: Direction, amount: Int, current: Int): Int {
        val distanceToZero = when (direction) {
            Direction.RIGHT -> if (current == 0) modulus else modulus - current
            Direction.LEFT  -> if (current == 0) modulus else current
        }
        return if (amount < distanceToZero) 0 else 1 + (amount - distanceToZero) / modulus
    }

    fun splitOnFirstChar(line: String): Pair<Direction, Int> =
        Pair(Direction.fromSymbol(line.take(1)), line.drop(1).toInt())

    fun applyMove(direction: Direction, amount: Int, current: Int): Int =
        when (direction) {
            Direction.RIGHT -> (current + amount) % modulus
            Direction.LEFT -> ((current - amount) % modulus + modulus) % modulus
        }
}
