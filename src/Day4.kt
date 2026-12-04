import utils.resource

fun main() {
    val codes = resource("Day4.txt").lines()
    Day4(codes).printResults()
}

class Day4(val codes: List<String>) : Day() {
    override fun part1(): Int = codes.sumOf { code ->
        code.shortestPattern()
    }

    override fun part2(): Int = codes.joinToString("").shortestPattern()

    fun String.shortestPattern() = (1..<length).firstOrNull { n ->
        chunked(n).map { it.padEnd(n, '?') }.fold("?".repeat(n).asIterable()) { known, curr ->
            known.mapIndexed { idx, ch ->
                when (ch) {
                    '?' -> curr[idx]
                    else -> {
                        when (curr[idx]) {
                            '?', ch -> ch
                            else -> return@firstOrNull false
                        }
                    }
                }
            }
        }

        true
    } ?: length
}
