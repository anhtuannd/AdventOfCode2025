package y2026

import aoc.Input
import aoc.Solution

class Day03(input: Input): Solution {
    private val data = input.lines
    private val vertexes = data.mapIndexed { row, str ->
        str.mapIndexedNotNull { column, ch ->
            if (ch == '#') row to column else null
        }
    }.flatten()

    fun isSquare(p1: Pair<Int, Int>, p2: Pair<Int, Int>, isSameLine: Boolean): Boolean {
        if (isSameLine && p1.first != p2.first) return false
        val rowDiff = p1.first - p2.first
        val columnDiff = p1.second - p2.second
        val p3 = p2.first + columnDiff to p2.second + rowDiff
        val p4 = p1.first + columnDiff to p1.second + rowDiff
        return  (p3.isVertex() && p4.isVertex())
    }

    fun Pair<Int, Int>.isVertex() : Boolean {
        if (data.size <= first || data[first].length <= second) return false
        return data[first][second] == '#'
    }

    fun solve(isSameLine: Boolean): Int {
        var count = 0
        for (i in 0..<vertexes.lastIndex) {
            for (j in i+1..<vertexes.lastIndex) {
                if (isSquare(vertexes[i], vertexes[j], isSameLine = true)) {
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