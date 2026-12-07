package _2026.d5

import _2021.d18.split
import util.Day
import util.readFullText
import kotlin.system.measureNanoTime

private class Button(val action: String) {
    fun apply(on: Long): Long {
        if (action == "bksp") return on / 10
        if (action == "oct") return on.toString(8).let { if (it.length > 4) on else it.toLong() }
        if (action.contains("->")) {
            val from = action.first()
            val to = action.last()

            return on.toString().replace(from, to).toLong().let { if (it > 9999) on else it }
        }

        return when (action.first()) {
            '*' -> on * action.drop(1).toLong()
            '/' -> on / action.drop(1).toLong()
            else -> (on.toString() + action).toLong()
        }.let { if (it > 9999) on else it }
    }

    override fun toString(): String {
        return action
    }
}

class Day5(private val isTest: Boolean, override val input: String) : Day<Long>(input) {
    private val buttons = input.split(" ").map { Button(it.substring(1 until it.lastIndex)) }

    private fun possibilities(max: Int = -1): MutableSet<Long> {
        val queue = mutableListOf(0L to 3)
        val seen = mutableSetOf<Long>(0)

        while (queue.isNotEmpty()) {
            val current = queue.removeAt(0)

            seen.add(current.first)

            if (max != -1 && current.second == 0) continue

            buttons.forEach {
                val next = it.apply(current.first)

                if (!seen.contains(next)) {
                    queue.add(next to current.second - 1)
                }
            }
        }

        return seen
    }

    override fun solve1() = possibilities(3).sumOf { it }

    override fun solve2() = possibilities().sumOf { it }
}

fun main() {
    var day: Day5
    println("Temps construction : ${measureNanoTime { day = Day5(false, readFullText("_2026/d5/input")) } / 1e9}s")
    println("Temps partie 1 : ${measureNanoTime { println("Part 1 : " + day.solve1()) } / 1e9}s")
    println("Temps partie 2 : ${measureNanoTime { println("Part 2 : " + day.solve2()) } / 1e9}s")

    println()

    for (i in 1..5) {
        try {
            var dayTest: Day5
            println("Test $i")
            println(
                "Temps construction : ${
                    measureNanoTime {
                        dayTest = Day5(false, readFullText("_2026/d5/test$i"))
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