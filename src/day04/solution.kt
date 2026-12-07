package day04

import java.io.File

fun compute(barcode: String): Int {
    val known = barcode.withIndex().filter { it.value != '?' }
    return (1..barcode.length).first { k ->
        known.groupBy { it.index % k }
            .all { (_, colors) ->
                colors.distinctBy { it.value }.size == 1
            }
    }
}

fun first(inp: String): Int {
    return inp.lineSequence().sumOf { compute(it) }
}

fun second(inp: String): Int {
    return compute(inp.filter { it != '\n' })
}

fun main() {
    val testInput = File("src/day04/test-input.txt").readText()
    val input = File("src/day04/input.txt").readText()
    println(first(input))
    println(second(input))
}
