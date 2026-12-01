package y2026

import aoc.Input
import aoc.Solution
import kotlin.to

class Day01(input: Input): Solution {
    private val data = input.lines.map { it.trim().toInt() }
    private val freqMap = data.groupingBy { it }.eachCount()
    private val countArray = Array<MutableList<Int>>(data.size + 1) { mutableListOf() }

    init {
        for ((num, freq) in freqMap) {
            countArray[freq].add(num)
        }
    }

    fun getTopKResult(range: IntProgression, k: Int): Int {
        val resultArray = mutableListOf<Int>()
        var result = 1
        for (i in range) {
            for (n in countArray[i]) {
                resultArray.add(n)
                result *= n
                if (resultArray.size == 3) return result
            }
        }
        return result
    }

    override fun part1(): Any {
        return getTopKResult(countArray.size - 1 downTo 0, 3)
    }



    override fun part2(): Any {
        return getTopKResult(countArray.indices, 3)
    }
}