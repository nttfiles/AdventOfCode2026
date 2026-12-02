import utils.resource
import kotlin.collections.windowed

fun main() {
    val chars = resource("Day2.txt")
    Day2(chars).printResults()
}

class Day2(val chars: String) : Day() {
    val order = "roygbv".mapIndexed { idx, ch -> ch to idx }.toMap()

    override fun part1(): Int {
        return "r$chars".toList().distance()
    }

    override fun part2(): Int {
        return "r$chars".toList().sortedBy { (-order[it]!! + 6) % 6 }.distance()
    }

    fun Iterable<Char>.distance() = windowed(2).sumOf { (first, second) ->
        ((order[second]!! - order[first]!! + 5) % 6 + 1)
    }
}
