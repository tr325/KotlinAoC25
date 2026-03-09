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

    fun part2(): Int = countZeroCrossings(Utils.readResource(PART1_INPUT).lines())

    fun countZeroIntermediateResults(lines: List<String>): Int =
        accumulateOverMoves(lines) { instruction, cur ->
            if (applyMove(instruction, cur) == 0) 1 else 0
        }

    fun countZeroCrossings(lines: List<String>): Int =
        accumulateOverMoves(lines) { instruction, cur ->
            crossingsFromMove(instruction, cur)
        }

    fun crossingsFromMove(move: Pair<Direction, Int>, current: Int): Int {
        val (direction, magnitude) = move
        val distanceToZero = when (direction) {
            Direction.RIGHT -> if (current == 0) modulus else modulus - current
            Direction.LEFT  -> if (current == 0) modulus else current
        }
        return if (magnitude < distanceToZero) 0 else 1 + (magnitude - distanceToZero) / modulus
    }

    fun applyMove(move: Pair<Direction, Int>, current: Int): Int {
        val (direction, magnitude) = move
        return when (direction) {
            Direction.RIGHT -> (current + magnitude) % modulus
            Direction.LEFT -> ((current - magnitude) % modulus + modulus) % modulus
        }
    }

    fun splitOnFirstChar(line: String): Pair<Direction, Int> =
        Pair(Direction.fromSymbol(line.take(1)), line.drop(1).toInt())

    private fun accumulateOverMoves(lines: List<String>, accumulate: (Pair<Direction, Int>, Int) -> Int): Int {
        var current = INITIAL
        var total = 0
        for (line in lines) {
            val instruction = splitOnFirstChar(line)
            total += accumulate(instruction, current)
            current = applyMove(instruction, current)
        }
        return total
    }
}
