package com.tomrenner

object Utils {

    fun readLines(path: String): List<String> =
        Utils::class.java.getResource("/$path")!!.readText().trim().lines()
}
