package io.studios.freshman

import java.net.URL

fun main() {

    val resultsByConstituency: List<ElectionResult> = getResource(fileName = "results.csv")
        .readText()
        .lines()
        .map { line ->
            // TODO quick and dirty replacing to get it into the right state -> make this less brittle
            line.trim().replace("\",", "").replace("\"", "")
        }.map { line ->
            // TODO quick and dirty splitting and getting to map data -> make this less brittle
            val entries = line.split(", ")
            val constituencyName = entries[0]

            val results = entries.subList(1, entries.size)
                .chunked(2)
                .associate { Party.fromCode(code = it[1]) to it[0].toInt() }

            ElectionResult(constituencyName, results)
        }

    resultsByConstituency.forEach {
        println(it.resultString)
    }

}

private fun getResource(fileName: String): URL = ElectionResult::class.java
    .classLoader
    .getResource(fileName)
    ?: throw IllegalArgumentException("File not found: $fileName")