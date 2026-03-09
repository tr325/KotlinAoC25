package com.tomrenner

object Utils {

    fun readLines(path: String): List<String> =
        Utils::class.java.getResource("/$path")!!.readText().trim().lines()

    fun gridSize(lines: List<String>): Pair<Int, Int> = Pair(lines[0].length, lines.size)

    fun gridSize(path: String): Pair<Int, Int> = gridSize(readLines(path))

    fun buildNeighbours(lines: List<String>): List<List<List<Char>>> {
        val (width, height) = gridSize(lines)
        return (0 until width).map { x ->
            (0 until height).map { y ->
                (-1..1).flatMap { dx ->
                    (-1..1).mapNotNull { dy ->
                        if (dx == 0 && dy == 0) null
                        else {
                            val nx = x + dx
                            val ny = y + dy
                            if (nx in 0 until width && ny in 0 until height) lines[ny][nx]
                            else null
                        }
                    }
                }
            }
        }
    }

    fun buildNeighbours(path: String): List<List<List<Char>>> = buildNeighbours(readLines(path))
}
