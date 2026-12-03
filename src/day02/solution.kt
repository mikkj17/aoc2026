package day02

import java.io.File

fun compute(inp: String): Int {
    val chars = listOf('r', 'o', 'y', 'g', 'b', 'v')
    var position = 0
    for (instruction in inp) {
        val currentPosition = position % chars.size
        val nextPosition = chars.indexOf(instruction)
        position += nextPosition - currentPosition

        if (nextPosition <= currentPosition) {
            position += chars.size
        }
    }

    return position
}

fun first(inp: String): Int {
    return compute(inp)
}

fun second(inp: String): Int {
    val weights = listOf('o', 'y', 'g', 'b', 'v', 'r')

    return compute(
        inp.toList()
            .sortedByDescending { weights.indexOf(it) }
            .joinToString("")
    )
}

fun main() {
    val testInput = File("src/day02/test-input.txt").readText()
    val testInput2 = File("src/day02/test-input2.txt").readText()
    val input = File("src/day02/input.txt").readText()
    println(first(input))
    println(second(input))
}
