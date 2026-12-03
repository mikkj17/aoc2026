package day01

import java.io.File

fun compute(inp: String, sorting: (Int) -> Int): Int {
    return inp.lineSequence()
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { sorting(it.value) }
        .take(3)
        .fold(1) { acc, (id, _) -> acc * id }
}

fun first(inp: String): Int {
    return compute(inp) { it }
}

fun second(inp: String): Int {
    return compute(inp) { -it }
}

fun main() {
    val testInput = File("src/day01/test-input.txt").readText()
    val input = File("src/day01/input.txt").readText()
    println(first(input))
    println(second(input))
}
