package _2026.d4

import util.Day
import util.readFullText
import kotlin.system.measureNanoTime

class Day4(private val isTest: Boolean, override val input: String) : Day<Long>(input) {
    private val lines = input.split("\n")

    private fun shortestInstructions(line: String): String {
        for (i in 1..line.lastIndex) {
            val instructions = MutableList(i) { '?' }
            var isValid = true

            for (j in line.indices) {
                val letter = line[j]
                if (letter == '?') continue

                if (instructions[j % i] == '?') {
                    instructions[j % i] = letter
                    continue
                }

                if (instructions[j % i] != letter) {
                    isValid = false
                    break
                }
            }

            if (isValid) {
                println("$line -> $instructions")
                return instructions.joinToString("")
            }
        }

        return line
    }

    override fun solve1(): Long = lines.sumOf { shortestInstructions(it).length }.toLong()

    override fun solve2(): Long = shortestInstructions(lines.joinToString("")).length.toLong()
}

fun main() {
    var day: Day4
    println("Temps construction : ${measureNanoTime { day = Day4(false, readFullText("_2026/d4/input")) } / 1e9}s")
    println("Temps partie 1 : ${measureNanoTime { println("Part 1 : " + day.solve1()) } / 1e9}s")
    println("Temps partie 2 : ${measureNanoTime { println("Part 2 : " + day.solve2()) } / 1e9}s")

    println()

    for (i in 1..5) {
        try {
            var dayTest: Day4
            println("Test $i")
            println(
                "Temps construction : ${
                    measureNanoTime {
                        dayTest = Day4(false, readFullText("_2026/d4/test$i"))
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