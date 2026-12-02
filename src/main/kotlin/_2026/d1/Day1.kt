package _2026.d1

import util.Day
import util.readFullText
import kotlin.system.measureNanoTime

class Day1(private val isTest: Boolean, override val input: String) : Day<Long>(input) {
    private val numbers = input.split("\n").map { it.toLong() }
    private val occurrences = numbers.groupBy { it }.map { it.key to it.value.size.toLong() }.sortedBy { it.second }.map { it.first }

    override fun solve1(): Long = occurrences.takeLast(3).reduce { acc, pair -> acc * pair }

    override fun solve2(): Long = occurrences.take(3).reduce { acc, pair -> acc * pair }
}

fun main() {
    var day: Day1
    println("Temps construction : ${measureNanoTime { day = Day1(false, readFullText("_2026/d1/input")) } / 1e9}s")
    println("Temps partie 1 : ${measureNanoTime { println("Part 1 : " + day.solve1()) } / 1e9}s")
    println("Temps partie 2 : ${measureNanoTime { println("Part 2 : " + day.solve2()) } / 1e9}s")

    println()

    for (i in 1..5) {
        try {
            var dayTest: Day1
            println("Test $i")
            println(
                "Temps construction : ${
                    measureNanoTime {
                        dayTest = Day1(false, readFullText("_2026/d1/test$i"))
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