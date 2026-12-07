import utils.resource
import utils.words

fun main() {
    val lines = resource("Day7.txt").lines()
    Day7(lines).printResults()
}

class Day7(lines: List<String>) : Day() {
    val positions = lines.associate { line ->
        val words = line.words()
        val name = words.first()

        name to when {
            "at" in words -> words.last()
                .split(",")
                .map { it.toInt() }
                .let { (x, y) -> Absolute(name, x, y) }

            "from" in words -> {
                val relative = words.last()
                val (x, y) = words[2]
                    .split(",")
                    .map { it.toInt() }
                Relative(name, relative, x, y)
            }

            else -> words.takeLast(3)
                .let { (first, _, second) ->
                    Between(name, first, second)
                }
        }
    }.toMutableMap()

    override fun part1(): Pair<Int, Int> =
        positions["SHOVEL"]!!.position

    override fun part2(): Pair<Int, Int> {
        TODO()
    }

    class Absolute(override val name: String, val x: Int, val y: Int) : Position {
        override val position by lazy {
            Pair(x, y)
        }
    }

    inner class Relative(override val name: String, val to: String, val x: Int, val y: Int) : Position {
        override val position by lazy {
            positions[to]!!.position.let { it.first + x to it.second + y }
        }
    }

    inner class Between(override val name: String, val first: String, val second: String) : Position {
        override val position by lazy {
            val firstPos = positions[first]!!.position
            val secondPos = positions[second]!!.position

            (firstPos.first + secondPos.first) / 2 to (firstPos.second + secondPos.second) / 2
        }
    }
}

sealed interface Position {
    val name: String
    val position: Pair<Int, Int>
}


