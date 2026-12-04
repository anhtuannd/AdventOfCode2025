package y2026

import aoc.Input
import aoc.Solution
import kotlin.collections.groupingBy

class Day02(input: Input): Solution {
    private val data = input.lines.first()
    private val freqMap = data.map { it }.groupingBy { it }.eachCount().toMutableMap()

    val route = "roygbv"
    fun colorToPosition(color: Char): Int = route.indexOf(color)

    fun nextDistance(current: Char, next: Char, forward: Boolean = true): Int {
        val prev = colorToPosition(current)
        val next = colorToPosition(next)
        return if (next > prev) next - prev else 6 + next - prev
    }

    fun nextPosition(current: Char, distance: Int): Char {
        val currentPos = colorToPosition(current)
        val next = currentPos + distance
        return if (next < 6) route[next] else route[next - 6]
    }

    override fun part1(): Any {
        var distance = 0
        var prev = 'r'
        for (element in data) {
            distance += nextDistance(prev, element)
            prev = element
        }
        return distance
    }



    override fun part2(): Any {
        var distance = 0
        var prev = 'r'
        for (i in data.indices) {
            for (j in 6 downTo 1) {
                val nextPos = nextPosition(prev, j)
                val freq = freqMap[nextPos]
                if (freq != null && freq > 0) {
                    freqMap[nextPos] = freq - 1
                    distance += j
                    prev = nextPos
                    break
                }
            }
        }
        return distance
    }
}