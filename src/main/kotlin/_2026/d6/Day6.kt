package _2026.d6

import util.Day
import util.allInts
import util.readFullText
import kotlin.math.min
import kotlin.system.measureNanoTime

data class Light(val number: Int, val neighbors: MutableSet<Light> = mutableSetOf()) : Comparable<Light> {
    val map = mutableMapOf(this to 0)

    fun bfs() {
        val queue = neighbors.map { it to 1 }.toMutableList()
        val seen = mutableSetOf(this)

        while (queue.isNotEmpty()) {
            val current = queue.removeAt(0)

            map[current.first] = current.second

            seen.add(current.first)

            for (nextNeighbors in current.first.neighbors) {
                if (nextNeighbors !in seen && !queue.any { it.first == nextNeighbors }) {
                    queue.add(nextNeighbors to current.second + 1)
                }
            }

        }
    }

    override fun compareTo(other: Light): Int = neighbors.size - other.neighbors.size

    override fun toString(): String {
        return "$number"
    }

    override fun hashCode(): Int {
        return number.hashCode()
    }
}

class Day6(private val isTest: Boolean, override val input: String) : Day<Long>(input) {
    private val lights = mutableMapOf<Int, Light>()

    init {
        val lines = input.split("\n").map { it.replace("-", "x") }.map(String::allInts)

        for (l in lines) {
            for (int in l) {
                lights[int] = Light(int)
            }
        }

        for (l in lines) {
            val light = lights[l.first()]!!

            for (neighbor in l.drop(1)) {
                light.neighbors.add(lights[neighbor]!!)
                lights[neighbor]!!.neighbors.add(light)
            }
        }
    }

    override fun solve1(): Long {
        val corners = lights.values.filter { it.neighbors.size == 2 }
        corners.forEach { it.bfs() }

        val distance = min(corners.first().map[corners[1]]!!, corners.first().map[corners[2]]!!)
        var candidates = corners.first().map.filter { it.value == distance }.map { it.key }.toMutableSet()

        for (corner in corners.drop(1)) {
            candidates = corner.map.filter { it.value == distance }.map { it.key }.intersect(candidates).toMutableSet()
        }

        return candidates.first().number.toLong()
    }


    override fun solve2(): Long {
        val dists = lights.values.filter { it.neighbors.size == 2 }.map { it.map }
        val vector = mutableListOf<Int>()

        for (sign in listOf(1, -1)) {
            val candidate = dists.first { 
                val d1 = it.getValue(lights[1]!!)
                val d3 = it.getValue(lights[3]!!)

                d3 - d1 == sign * 5 + 9
            }

            vector.add(
                candidate[lights[2026]]!! -
                        candidate[lights[1]]!!
            )
        }
        
        val (u, v) = vector

        val x = (u + v) / 2 + 47
        val y = (u - v) / 2 + 30

        return x * 100L + y
    }


}

fun main() {
    var day: Day6
    println("Temps construction : ${measureNanoTime { day = Day6(false, readFullText("_2026/d6/input")) } / 1e9}s")
    println("Temps partie 1 : ${measureNanoTime { println("Part 1 : " + day.solve1()) } / 1e9}s")
    println("Temps partie 2 : ${measureNanoTime { println("Part 2 : " + day.solve2()) } / 1e9}s")

    println()

    for (i in 1..5) {
        try {
            var dayTest: Day6
            println("Test $i")
            println(
                "Temps construction : ${
                    measureNanoTime {
                        dayTest = Day6(false, readFullText("_2026/d6/test$i"))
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