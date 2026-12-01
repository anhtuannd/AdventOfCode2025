package aoc

import java.io.File

class Input(val text: String) {
    val lines: List<String> by lazy { text.lines().dropLastWhile { it.isBlank() } }

    companion object {
        fun file(year: Int, day: Int, root: File = File("input")): File =
            File(root, "$year/%02d.txt".format(day))

        fun load(year: Int, day: Int): Input = Input(file(year, day).readText())
    }
}
