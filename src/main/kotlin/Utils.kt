package com.tomrenner

object Utils {

    fun readInput(day: String): String =
        Utils::class.java.getResource("/input/$day.txt")!!.readText().trim()

    fun readLines(day: String): List<String> =
        readInput(day).lines()

    fun readResource(path: String): String =
        Utils::class.java.getResource("/$path")!!.readText().trim()
}
