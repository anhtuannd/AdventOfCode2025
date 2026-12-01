package y2025

import aoc.Input
import aoc.Solution

class Day05(input: Input) : Solution {
    private val rangeList: List<Pair<Long, Long>>
    private val itemList: List<Long>

    init {
        val blank = input.lines.indexOfFirst { it.isBlank() }.let { if (it < 0) input.lines.size else it }
        rangeList = input.lines.subList(0, blank).map {
            Pair(it.substringBefore("-").toLong(), it.substringAfter("-").toLong())
        }
        itemList = input.lines.drop(blank + 1).filter { it.isNotBlank() }.map { it.trim().toLong() }
    }

    override fun part1(): Any = itemList.count { item ->
        rangeList.any { range -> item in range.first..range.second }
    }

    override fun part2(): Any {
        val sorted = rangeList.sortedBy { it.first }
        var count = 0L
        var index = 0
        while (index < sorted.size) {
            val start = sorted[index].first
            var end = sorted[index].second
            index++
            while (index < sorted.size && sorted[index].first <= end) {
                if (sorted[index].second > end) {
                    end = sorted[index].second
                }
                index++
            }
            count += end - start + 1
        }
        return count
    }
}
