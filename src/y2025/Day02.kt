package y2025

import aoc.Input
import aoc.Solution
import kotlin.math.abs
import kotlin.math.log10
import kotlin.math.pow

class Day02(input: Input) : Solution {
    private val ranges = input.text.trim().split(",").map { item ->
        item.substringBefore("-").trim().toLong()..item.substringAfter("-").trim().toLong()
    }

    override fun part1(): Any = sumErrors(::isErrorV1)

    override fun part2(): Any = sumErrors(::isErrorV2)

    private fun sumErrors(isError: (Long) -> Boolean): Long =
        ranges.sumOf { range -> range.filter(isError).sum() }

    private fun isErrorV1(number: Long): Boolean {
        val numberOfDigit = log10(abs(number.toDouble())).toLong() + 1
        if (numberOfDigit % 2L == 1L) return false
        val divider = 10.0.pow((numberOfDigit / 2L).toDouble()).toLong()
        return number / divider == number % divider
    }

    private fun isErrorV2(number: Long): Boolean {
        val numberOfDigit = log10(abs(number.toDouble())).toLong() + 1
        if (numberOfDigit < 2L) return false
        val halfLength = numberOfDigit / 2L
        for (repeatLength in 1L..halfLength) {
            if (numberOfDigit % repeatLength == 0L) {
                val divider = 10.0.pow(repeatLength.toDouble()).toLong()
                var remainder = number
                val modulus = number % divider
                while (remainder % divider == modulus) {
                    remainder /= divider
                }
                if (remainder == 0L) {
                    return true
                }
            }
        }
        return false
    }
}
