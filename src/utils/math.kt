package utils

import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.log
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.roundToLong
import kotlin.math.sqrt

fun Int.pow(n: Int) = toFloat().pow(n).roundToInt()
fun Long.pow(n: Int) = toFloat().pow(n).roundToLong()

fun sqrt(x: Int) = sqrt(x.toFloat())
fun sqrt(x: Long) = sqrt(x.toDouble())

fun floorToInt(x: Double) = floor(x).roundToInt()
fun ceilToInt(x: Double) = ceil(x).roundToInt()

fun Int.toBase(n: Int): Int {
    check(n in 1..10)

    val maxExponent = floorToInt(log(this.toDouble(), n.toDouble()))

    return (maxExponent downTo 0).fold(0 to this) { (res, rem), e ->
        val digit = rem / n.pow(e)

        res * 10 + digit to rem - digit * n.pow(e)
    }.first
}
