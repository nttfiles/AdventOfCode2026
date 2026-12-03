import utils.Matrix
import utils.charMatrix
import utils.indexed
import utils.resource
import utils.floorToInt
import utils.ceilToInt
import kotlin.math.roundToInt

fun main() {
    val chars = resource("Day3.txt").charMatrix()
    Day3(chars).printResults()
}

class Day3(val field: Matrix<Char>) : Day() {
    val trees = field.indexed().flatten().filter { it.second == '#' }.map { it.first }.toSet()
    val dimensions = Pair(field.lastIndex, field.first().lastIndex)

    override fun part1(): Int = field.centers().sumOf { (x, y) ->
        val maxSize = minOf(x, y, dimensions.first - x, dimensions.second - y)

        (1..ceilToInt(maxSize)).count { halfSize ->
            trees.containsAll(square(Pair(x, y), halfSize))
        }
    }

    override fun part2(): Int = field.centers().sumOf { (x, y) ->
        val maxSize = minOf(x, y, dimensions.first - x, dimensions.second - y)

        (1..ceilToInt(maxSize)).sumOf { halfSize ->
            (0..<((halfSize - x % 1) * 2).roundToInt()).count { offset ->
                trees.containsAll(square(Pair(x, y), halfSize, offset))
            }
        }
    }

    fun <T> Matrix<T>.centers() = (1..<lastIndex * 2).flatMap { x ->
        (1..last().lastIndex).map { y -> Pair(x / 2.0, y - (x / 2.0) % 1) }
    }

    fun square(center: Pair<Double, Double>, halfSize: Int, offset: Int = 0): List<Pair<Int, Int>> =
        center.let { (x, y) ->
            listOf(
                Pair(ceilToInt(x- halfSize + offset), ceilToInt(y - halfSize)), // TR
                Pair(ceilToInt(x - halfSize), floorToInt(y + halfSize - offset)), // BR
                Pair(floorToInt(x + halfSize), ceilToInt(y - halfSize + offset)), // TL
                Pair(floorToInt(x + halfSize - offset), floorToInt(y + halfSize)), // BL
            )
        }
}
