import utils.floorToInt
import utils.pow
import utils.resource
import utils.toBase
import utils.words
import kotlin.math.log10

fun main() {
    val buttons = resource("Day5.txt").words().map { it.trim('[', ']') }.map { Button(it) }
    Day5(buttons).printResults()
}

class Day5 internal constructor(private val buttons: List<Button>) : Day() {
    override fun part1(): Int = solve(2).sum()

    override fun part2(): Int = solve().sum()

    fun solve(limit: Int = Int.MAX_VALUE): Set<Int> {
        val cache = mutableSetOf(0)

        var i = 0
        while(i++ <= limit) {
            val next = cache.flatMap { n -> buttons.map { it.press(n) } }.filterNotNull() - cache

            if (next.isEmpty()) break
            else cache.addAll(next)
        }

        return cache
    }

    private fun Button.press(num: Int) = operation(num).let {
        if (it >= 10000) null else it
    }
}

internal class Button(label: String) {
    val operation = when {
        label.contains("*") -> { r: Int ->
            r * label.substringAfter("*").toInt()
        }
        label.contains("/") -> { r: Int ->
            r / label.substringAfter("/").toInt()
        }
        label.contains("->") -> { r: Int ->
            r.toString().replace(label.substringBefore("->"), label.substringAfter("->")).toInt()
        }
        label.contains("*") -> { r: Int ->
            r * label.substringAfter("*").toInt()
        }
        label == "oct" -> { r ->
            r.toBase(8)
        }
        label == "bksp" -> { r ->
            r / 10
        }
        else -> { r ->
            val addition = label.toInt()
            val digits = floorToInt(log10(addition.toDouble())) + 1
            r * 10.pow(digits) + addition
        }
    }
}
