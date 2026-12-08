import utils.resource

fun main() {
    val (seed, start, length) = resource("Day8.txt").lines().map { it.substringAfterLast(" ") }
    Day8(seed, start.toInt() - 1, length.toInt()).printResults()
}

class Day8(val seed: String, val start: Int, val length: Int) : Day() {
    override fun part1(): String {
        var pw = seed

        var idx = 0
        var subLength = 1

        while (pw.length < start + length) {
            val sub = pw.substring(idx, idx + subLength)

            idx++
            subLength++

            pw += sub.reversed()
        }

        return pw.substring(start, start + length)
    }

    override fun part2(): String {
        TODO()
    }
}
