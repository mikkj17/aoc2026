package day05

import java.io.File

fun <T> List<T>.cartesianProduct(r: Int): Sequence<List<T>> = sequence {
    if (r <= 0) {
        yield(emptyList())
        return@sequence
    }

    for (element in this@cartesianProduct) {
        for (permutation in cartesianProduct(r - 1)) {
            yield(listOf(element) + permutation)
        }
    }
}

fun compute(value: Int, button: String): Int {
    val arg = button.removeSurrounding("[", "]")

    return when {
        arg == "bksp" -> value / 10
        arg == "oct" -> value.toString(8).toInt()

        "->" in arg -> {
            val (a, b) = arg.split("->")
            value.toString().replace(a, b).toInt()
        }

        arg.startsWith("/") -> value / arg.drop(1).toInt()
        arg.startsWith("*") -> value * arg.drop(1).toInt()

        else -> (value.toString() + arg).toInt()
    }
}

fun first(inp: String): Int {
    val buttons = inp.split(" ")
    val perms = buttons.cartesianProduct(1) + buttons.cartesianProduct(2) + buttons.cartesianProduct(3)
    return perms.map { it.fold(0, ::compute) }.distinct().sum()
}

fun second(inp: String): Int {
    val buttons = inp.split(" ")
    val visited = mutableSetOf(0)
    val queue = ArrayDeque<Int>()
    queue.addLast(0)

    while (queue.isNotEmpty()) {
        val current = queue.removeFirst()

        for (button in buttons) {
            val next = compute(current, button)
            if (next < 10000 && visited.add(next)) {
                queue.addLast(next)
            }
        }
    }

    return visited.sum()
}

fun main() {
    val testInput = File("src/day05/test-input.txt").readText()
    val input = File("src/day05/input.txt").readText()
    println(first(input))
    println(second(input))
}
