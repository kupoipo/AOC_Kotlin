package _2026.d2

import util.Day
import util.readFullText
import kotlin.math.abs
import kotlin.system.measureNanoTime

class Day2(private val isTest: Boolean, override val input: String) : Day<Long>(input) {
    private val series = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)

    private fun calculus(s: String): Long {
        return s.fold(0 to 'r') { acc, current ->
            val from = series[acc.second]!!
            val to = series[current]!!
            if (from < to) {
                acc.first + to - from to current
            } else {
                acc.first + to - from + 6 to current
            }
        }.first.toLong()
    }

    override fun solve1(): Long = calculus(input)
    override fun solve2(): Long = calculus(input.toMutableList().sortedByDescending {
        if (it == 'r') 6
        else series[it]
    }.joinToString(""))
}

fun main() {
    var day: Day2
    println("Temps construction : ${measureNanoTime { day = Day2(false, readFullText("_2026/d2/input")) } / 1e9}s")
    println("Temps partie 1 : ${measureNanoTime { println("Part 1 : " + day.solve1()) } / 1e9}s")
    println("Temps partie 2 : ${measureNanoTime { println("Part 2 : " + day.solve2()) } / 1e9}s")

    println()

    for (i in 1..5) {
        try {
            var dayTest: Day2
            println("Test $i")
            println(
                "Temps construction : ${
                    measureNanoTime {
                        dayTest = Day2(false, readFullText("_2026/d2/test$i"))
                    } / 1e9
                }s")
            println("Temps partie 1 : ${measureNanoTime { println("Part 1 : " + dayTest.solve1()) } / 1e9}s")
            println("Temps partie 2 : ${measureNanoTime { println("Part 2 : " + dayTest.solve2()) } / 1e9}s")
            println()
        } catch (e: Exception) {
            break
        }
    }

}