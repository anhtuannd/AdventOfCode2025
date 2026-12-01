package y2025

import aoc.Input
import aoc.Solution
import common.Line
import common.Point
import common.getRectangle
import common.isIntersectWithAny
import kotlin.math.abs

class Day09(input: Input) : Solution {
    private val pointList = input.lines.map {
        Point(it.substringBefore(",").toLong(), it.substringAfter(",").toLong())
    }

    override fun part1(): Any {
        var max = 0L
        for (start in 0..<pointList.size - 1) {
            for (end in start + 1..<pointList.size) {
                max = maxOf(max, square(pointList[start], pointList[end]))
            }
        }
        return max
    }

    override fun part2(): Any {
        val lines = pointList.mapIndexed { index, point ->
            Line(point, pointList[(index + 1) % pointList.size])
        }

        var max = 0L
        for (i in 0..<pointList.size - 1) {
            for (j in i + 1..<pointList.size) {
                val start = pointList[i]
                val end = pointList[j]
                if (!getRectangle(start, end).isIntersectWithAny(lines)) {
                    max = maxOf(max, square(start, end))
                }
            }
        }
        return max
    }

    private fun square(start: Point, end: Point) = (abs(start.x - end.x) + 1) * (abs(start.y - end.y) + 1)
}
