package y2025

import aoc.Input
import aoc.Solution

class Day03(private val input: Input) : Solution {
    override fun part1(): Any = input.lines.sumOf { maxJoltage(it, 2) }

    override fun part2(): Any = input.lines.sumOf { maxJoltage(it, 12) }

    /** Largest number formed by picking [maxDigit] digits from [item], in order. */
    private fun maxJoltage(item: String, maxDigit: Int): Long {
        var total = 0L
        var currentStart = 0
        for (startPos in 0..<maxDigit) {
            var first = 0
            val lastItemPosition = item.length - (maxDigit - startPos - 1)
            for (pos in currentStart..<lastItemPosition) {
                if (first < (item[pos] - '0')) {
                    first = item[pos] - '0'
                    currentStart = pos + 1
                }
            }
            total = total * 10 + first
        }
        return total
    }
}
