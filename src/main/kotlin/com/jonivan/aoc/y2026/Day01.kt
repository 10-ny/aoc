package com.jonivan.aoc.y2026

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString

class Day01: Solution<String>() {

    private fun getAmount(list: List<Int>, number: Int): Int = list.count { it == number }

    private fun getTotalAmounts(input: String): MutableMap<Int, Int> {
        val linesAsInt = input.lines().map { it.toInt() }
        val totalAmounts = mutableMapOf<Int, Int>()

        linesAsInt.forEach { number ->
            if (!totalAmounts.containsKey(number)) {
                val amount = getAmount(linesAsInt, number)
                totalAmounts[number] = amount
            }
        }
        return totalAmounts
    }

    override fun partOne(input: String): Int {
        val sortedMap = getTotalAmounts(input).toList().sortedBy { (_, value) -> value }.slice(0 until 3).toMap()
        return sortedMap.entries.fold(1) { acc, value -> acc * value.key }
    }

    override fun partTwo(input: String): Int {
        val sortedMap = getTotalAmounts(input).toList().sortedBy { (_, value) -> value }.slice(0 until 3).toMap()
        return sortedMap.entries.fold(1) { acc, value -> acc * value.key }
    }
}


fun main() {
    val input = readFileAsString("src/main/resources/2026/input_day_01.txt")
    val day05 = Day01()
    day05.solvePart1(input)
}