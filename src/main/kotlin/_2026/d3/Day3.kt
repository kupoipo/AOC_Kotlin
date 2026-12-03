package _2026.d3

import util.*
import kotlin.system.measureNanoTime

class Day3(private val isTest: Boolean, override val input: String) : Day<Long>(input) {
    private val map = matrixFromString(input, ".") { it.toString() }
    private val points: List<Point> = map.let { map: Matrix<String> ->
        map.points().filter { map[it] == "#" }
    }

    private fun countRect(i: Int, part1: Boolean = false): Set<Set<Point>> {
        val res = mutableSetOf<Set<Point>>()
        for (j in i + 1 until points.size) {
            val p = points[i]
            val p2 = points[j]
            val vector = Point(y = p2.y - p.y, x = p2.x - p.x)
            
            if (vector.x < 0 || vector.y < 0) continue
            if (part1 && vector.x != 0L) continue

            val p3 = p2 + Point(x = -vector.y, y = vector.x)
            val p4 = p3 + Point(x = -vector.x, y = -vector.y)

            if (p3.inMap(map) && p4.inMap(map) && map[p3] == "#" && map[p4] == "#") {
                res.add(mutableSetOf(p, p2, p3, p4))
                continue
            }
        }
        return res
    }

    override fun solve1(): Long = points.indices.fold(mutableSetOf<Set<Point>>()) { acc, i ->
        acc.addAll(countRect(i, true))
        acc
    }.size.toLong()

    override fun solve2(): Long = points.indices.fold(mutableSetOf<Set<Point>>()) { acc, i ->
        acc.addAll(countRect(i))
        acc
    }.size.toLong()
}

fun main() {
    var day: Day3
    println("Temps construction : ${measureNanoTime { day = Day3(false, readFullText("_2026/d3/input")) } / 1e9}s")
    println("Temps partie 1 : ${measureNanoTime { println("Part 1 : " + day.solve1()) } / 1e9}s")
    println("Temps partie 2 : ${measureNanoTime { println("Part 2 : " + day.solve2()) } / 1e9}s")

    println()

    for (i in 1..5) {
        try {
            var dayTest: Day3
            println("Test $i")
            println(
                "Temps construction : ${
                    measureNanoTime {
                        dayTest = Day3(false, readFullText("_2026/d3/test$i"))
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