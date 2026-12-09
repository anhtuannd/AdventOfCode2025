package y2026

import aoc.Input
import aoc.Solution
import kotlin.math.abs

class Day03(input: Input): Solution {
    private val data = input.lines
    private val vertexes = data.flatMapIndexed { row, str ->
        str.mapIndexedNotNull { column, ch ->
            if (ch == '#') row to column else null
        }
    }

    fun isSquare(i: Int, j: Int, isSameLine: Boolean): Boolean {
        val p1 = vertexes[i]
        val p2 = vertexes[j]
        if (isSameLine && p1.first != p2.first) return false
        val rowDiff = abs(p1.first - p2.first)
        val columnDiff = abs(p1.second - p2.second)
        // p1.first is always equal or smaller than p2.first
        val isP2Right = p1.second <= p2.second
        val p3 = if (isP2Right) {
            p2.first + columnDiff to p2.second - rowDiff
        } else {
            p2.first + columnDiff to p2.second + rowDiff
        }
        val p4 = if (isP2Right) {
            p1.first + columnDiff to p1.second - rowDiff
        } else {
            p1.first + columnDiff to p1.second + rowDiff
        }
        if (!p3.isLaterThan(p2) || !p4.isLaterThan(p2) ) return false
        return  (p3.isVertex() && p4.isVertex())
    }

    fun Pair<Int, Int>.isVertex() : Boolean {
        return if (first in data.indices && second in data[first].indices) {
            data[first][second] == '#'
        } else false
    }

    fun Pair<Int, Int>.isLaterThan(point: Pair<Int, Int>) : Boolean {
         return when {
            first == point.first -> second > point.second
            else -> first > point.first
        }
    }

    fun solve(isSameLine: Boolean): Int {
        var count = 0
        for (i in 0..<vertexes.lastIndex) {
            for (j in i+1..<vertexes.lastIndex) {
                if (isSquare(i, j, isSameLine)) {
                    count++
                }
            }
        }
        return count
    }

    override fun part1(): Any {
        return solve(true)
    }

    override fun part2(): Any {
        return solve(false)
    }
}