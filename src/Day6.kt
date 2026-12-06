import utils.resource

fun main() {
    val points = resource("Day6.txt").lines().map { line ->
        val (a, b) = line.split("-")
        a.toInt() to b.split(",").mapTo(mutableSetOf()) { it.toInt() }
    }
    Day6(points).printResults()
}

class Day6(val input: List<Pair<Int, Set<Int>>>) : Day() {
    val connections = input.flatMap { p ->
        p.second.map { p.first to it }
    }.toSet()

    val points = input.map { it.first }.toSet()

    override fun part1(): Int {
        val localConnections = connections.toMutableSet()
        val localPoints = points.toMutableSet()

        while (localPoints.size > 1) {
            val edges = localPoints.filterTo(mutableSetOf()) { p -> localConnections.count { p in it } < 4 }
            localPoints.removeAll(edges)
            localConnections.removeIf { c -> edges.any { it in c } }
        }

        return localPoints.first()
    }

    override fun part2(): Int {
        TODO()
    }
}

operator fun <T> Pair<T, T>.contains(e: T) = first == e || second == e
