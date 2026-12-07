package day03

import java.io.File

typealias Position = Pair<Int, Int>

fun parse(inp: String): Set<Position> {
    val trees = mutableSetOf<Position>()

    for ((y, line) in inp.lines().withIndex()) {
        for ((x, value) in line.withIndex()) {
            if (value == '#') {
                trees.add(y to x)
            }
        }
    }

    return trees
}

fun first(inp: String): Int {
    val size = inp.length
    val trees = parse(inp)

    var squares = 0
    for (tree in trees) {
        val (y, x) = tree
        for (i in 1 until size) {
            if (
                y to x + i in trees &&
                y + i to x in trees &&
                y + i to x + i in trees
            ) {
                squares++
            }
        }
    }

    return squares
}

fun second(inp: String): Int {
    val trees = parse(inp)
    var squares = 0

    for (a in trees) {
        for (b in trees) {
            if (a == b) continue

            val dy = b.first - a.first
            val dx = b.second - a.second
            val c = (a.first - dx) to (a.second + dy)
            val d = (b.first - dx) to (b.second + dy)
            if (c in trees && d in trees) {
                squares++
            }
        }
    }

    return squares / 4
}

fun main() {
    val testInput = File("src/day03/test-input.txt").readText()
    val testInput2 = File("src/day03/test-input2.txt").readText()
    val input = File("src/day03/input.txt").readText()
    println(first(input))
    println(second(input))
}
