package com.tomrenner

object Utils {

    fun readLines(path: String): List<String> =
        Utils::class.java.getResource("/$path")!!.readText().trim().lines()

    fun gridSize(lines: List<String>): Pair<Int, Int> = Pair(lines[0].length, lines.size)

    fun gridSize(path: String): Pair<Int, Int> = gridSize(readLines(path))

    fun loadGrid(lines: List<String>): Array<CharArray> =
        Array(lines.size) { i -> lines[i].toCharArray() }
}
