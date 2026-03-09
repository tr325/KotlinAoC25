package com.tomrenner

class Day4 {

    companion object {
        const val INPUT = "input/day4/input.txt"
    }

    fun part1(): Int = countSparseSymbols(Utils.readLines(INPUT))

    fun countSparseSymbols(lines: List<String>): Int {
        val neighbours = Utils.buildNeighbours(lines)
        val (width, height) = Utils.gridSize(lines)
        var count = 0
        for (x in 0 until width) {
            for (y in 0 until height) {
                if (lines[y][x] == '@' && neighbours[x][y].count { it == '@' } <= 3) {
                    count++
                }
            }
        }
        return count
    }

    fun part2(): Int {
        // TODO
        return 0
    }
}
