package io.studios.freshman

data class ElectionResult(
    val constituencyName: String,
    val results: Map<Party, Int>
) {

    val totalVotes = results.values.sum()

    val winningEntry = results.maxBy { it.value }

    val resultString: String = buildString {
        appendLine("---------------------------------")
        appendLine("---------------------------------")
        appendLine("Constituency: $constituencyName")
        appendLine()
        appendLine("Winner:")
        appendLine("${winningEntry.key} with ${winningEntry.value} votes (${percentageString(winningEntry.value)}).")
        appendLine()
        appendLine("Results:")

        results.toList()
            .sortedByDescending { it.second }
            .forEach { appendLine("${it.first}: ${it.second} votes (${percentageString(it.second)})") }

        appendLine("---------------------------------")
        appendLine("---------------------------------")
    }

    fun percentageString(votes: Int): String = "%.1f".format((votes.toFloat() / totalVotes) * 100) + "%"

//    val resultString: String = """
//
//        ---------------------------------
//        ---------------------------------
//        Constituency: $constituencyName
//
//        Winner: ${winningEntry.key} (${winningEntry.value} votes)
//
//        Results:
//        ${results.toList().sortedByDescending { it.second }.joinToString("\n"){ "${it.first}: ${it.second} votes" }}
//        ---------------------------------
//        ---------------------------------
//
//    """.trimIndent()
}