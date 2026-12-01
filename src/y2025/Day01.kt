package y2025

import aoc.Input
import aoc.Solution
import kotlin.math.abs

class Day01(input: Input) : Solution {
    private val moves = input.lines.map { it.trim() }.filter { it.isNotEmpty() }.map { line ->
        Pair(line.startsWith("L"), line.substring(1).toInt())
    }

    /** Number of rotations that leave the dial on 0. */
    override fun part1(): Any {
        var current = 50
        var count = 0
        for ((isLeft, number) in moves) {
            current = rotate(current, isLeft, number)
            if (current == 0) count++
        }
        return count
    }

    /** Number of times the dial passes or lands on 0. */
    override fun part2(): Any {
        var current = 50
        var count = 0
        for ((isLeft, number) in moves) {
            val (next, countZero) = countPassZero(current, isLeft, number)
            current = next
            count += countZero
        }
        return count
    }

    private fun rotate(current: Int, isLeft: Boolean, number: Int): Int {
        val add = if (isLeft) -number else number
        return ((current + add) % 100 + 100) % 100
    }

    private fun countPassZero(current: Int, isLeft: Boolean, number: Int): Pair<Int, Int> {
        val add = if (isLeft) -number else number
        val nextPos = current + add
        val next = ((current + add) % 100 + 100) % 100
        val count = if (nextPos <= 0 && current > 0) abs(nextPos) / 100 + 1 else abs(nextPos) / 100
        return Pair(next, count)
    }
}
