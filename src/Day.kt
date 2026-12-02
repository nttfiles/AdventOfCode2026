import kotlin.system.measureTimeMillis

const val ANSI_INVERSE = "\u001B[1;100m"
const val ANSI_RESET = "\u001B[0;0m"

abstract class Day {
    abstract fun part1(): Any

    abstract fun part2(): Any

    fun printResults() {
        measureTimeMillis { println("Part 1: $ANSI_INVERSE${part1()}$ANSI_RESET") }
            .also { println("Completed in ${it}ms") }

        measureTimeMillis { println("Part 2: $ANSI_INVERSE${part2()}$ANSI_RESET") }
            .also { println("Completed in ${it}ms") }
    }
}
