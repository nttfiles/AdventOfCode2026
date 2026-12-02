import utils.resource

fun main() {
    val lines = resource("Day1.txt").lines().map { it.toInt() }
    Day1(lines).printResults()
}

class Day1(lines: List<Int>) : Day() {
    val partitions = lines.groupBy { it }.values

    override fun part1(): Int {
        val mostFrequent = partitions.sortedByDescending { it.size }.take(3).map { it.first() }
        return mostFrequent.fold(1) { i, j -> i * j }
    }

    override fun part2(): Int {
        val mostFrequent = partitions.sortedBy { it.size }.take(3).map { it.first() }
        return mostFrequent.fold(1) { i, j -> i * j }
    }
}
