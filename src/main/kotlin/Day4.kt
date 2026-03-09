package com.tomrenner

class Day4 {

    companion object {
        const val INPUT = "input/day4/input.txt"
        const val MARKER = '@'
    }

    private var grid: Array<CharArray> = emptyArray()

    fun part1(): Int = countSparseSymbols(Utils.readLines(INPUT))

    fun part2(): Int {
        loadGrid(Utils.readLines(INPUT))
        var total = 0
        var count: Int
        do {
            count = runPass()
            total += count
        } while (count > 0)
        return total
    }

    fun countSparseSymbols(lines: List<String>): Int {
        loadGrid(lines)
        return runPass()
    }

    fun runPass(): Int {
        val height = grid.size
        val width = if (height > 0) grid[0].size else 0
        val toMark = mutableListOf<Pair<Int, Int>>()
        for (y in 0 until height) {
            for (x in 0 until width) {
                if (grid[y][x] == MARKER && atNeighbourCount(x, y) <= 3) {
                    toMark.add(Pair(x, y))
                }
            }
        }
        for ((x, y) in toMark) grid[y][x] = 'x'
        return toMark.size
    }

    fun loadGrid(lines: List<String>) {
        grid = Utils.loadGrid(lines)
    }

    private fun atNeighbourCount(x: Int, y: Int): Int {
        val height = grid.size
        val width = grid[0].size
        var count = 0
        for (dx in -1..1) {
            for (dy in -1..1) {
                if (dx == 0 && dy == 0) continue
                val nx = x + dx
                val ny = y + dy
                if (nx in 0 until width && ny in 0 until height && grid[ny][nx] == MARKER) count++
            }
        }
        return count
    }


}
