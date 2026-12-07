package day01

import java.io.File

fun part1(input: String): Int {
    val lines = input.lines()
    val result = HashMap<Int, Int>()
    for (line in lines) {
        val number = line.toInt()

        if (result.containsKey(number)) {
            result.set(number, result.getValue(number) + 1)
        } else {
            result.put(number, 0)
        }
    }

    val answer = (result.entries.sortedBy { it.value }.reversed())

    return (answer[0].key * answer[1].key * answer[2].key)
}

fun part2(input: String): Int {
    val lines = input.lines()
    val result = HashMap<Int, Int>()

    for (line in lines) {
        val number = line.toInt()

        if (result.containsKey(number)) {
            result.set(number, result.getValue(number) + 1)
        } else {
            result.put(number, 0)
        }
    }

    val answer = (result.entries.sortedBy { it.value })

    return (answer[0].key * answer[1].key * answer[2].key)

}

fun main() {
    val input = File("days/day01/input.txt").readText().trimEnd()

    if (input.isBlank()) {
        println("days/day01/input.txt está vacío: pega tu input de Advent of Code.")
        return
    }

    println("Parte 1: ${part1(input)}")
    println("Parte 2: ${part2(input)}")
}
