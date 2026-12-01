package aoc

import java.io.File
import java.time.Year
import java.util.Properties
import kotlin.system.measureTimeMillis

/**
 * Runs Advent of Code solutions.
 *
 * Which year/day to run is read from, highest priority first:
 *   1. program arguments:   `2025 1`, or just `2025`
 *   2. system properties:   `-Dyear=2025 -Dday=1`
 *   3. `aoc.properties` in the working directory: `year=2025` / `day=1`
 * Anything not set means "all", so with nothing configured every solution is run.
 */
fun main(args: Array<String>) {
    val file = Properties().apply {
        File("aoc.properties").takeIf { it.isFile }?.reader()?.use { load(it) }
    }

    fun setting(name: String, argIndex: Int): Int? =
        (args.getOrNull(argIndex) ?: System.getProperty(name) ?: file.getProperty(name))
            ?.trim()?.takeIf { it.isNotEmpty() }?.toInt()

    val year = setting("year", 0)
    val day = setting("day", 1)

    val years = year?.let { listOf(it) } ?: (2015..Year.now().value).toList()
    val days = day?.let { listOf(it) } ?: (1..25).toList()

    val targets = years.flatMap { y -> days.mapNotNull { d -> solutionClass(y, d)?.let { Triple(y, d, it) } } }
    if (targets.isEmpty()) {
        println("No solutions found for year=${year ?: "all"} day=${day ?: "all"}")
        return
    }
    targets.forEach { (y, d, cls) -> run(y, d, cls) }
}

private fun solutionClass(year: Int, day: Int): Class<out Solution>? = try {
    Class.forName("y$year.Day%02d".format(day)).asSubclass(Solution::class.java)
} catch (_: ClassNotFoundException) {
    null
}

private fun run(year: Int, day: Int, cls: Class<out Solution>) {
    println("== $year Day %02d ==".format(day))
    val inputFile = Input.file(year, day)
    if (!inputFile.isFile) {
        println("  missing input: ${inputFile.path}")
        return
    }
    val solution = cls.getConstructor(Input::class.java).newInstance(Input.load(year, day))
    runPart("Part 1") { solution.part1() }
    runPart("Part 2") { solution.part2() }
}

private fun runPart(name: String, block: () -> Any) {
    var result: Any? = null
    val ms = try {
        measureTimeMillis { result = block() }
    } catch (_: NotImplementedError) {
        println("  $name: not implemented")
        return
    }
    println("  $name: $result  (${ms}ms)")
}
