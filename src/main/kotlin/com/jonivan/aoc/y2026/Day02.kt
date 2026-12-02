package com.jonivan.aoc.y2026

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString

class Day02 : Solution<String>() {
    // roygbv
    private val waypoints = listOf('r','o','y','g','b','v')

    override fun partOne(input: String): Int {
        val toChar = input.toCharArray()
        var totalDistance = 0
        var current = 'r'

        toChar.forEach { ch ->
            totalDistance += (waypoints.indexOf(ch) - waypoints.indexOf(current)).mod(6).let { if (it == 0) 6 else it }
            current = ch
        }
        return totalDistance
    }

    override fun partTwo(input: String): Any {
        val sorted = input.toList()
            .sortedByDescending { listOf('o','y','g','b','v','r').indexOf(it) }
            .joinToString("")

        return partOne(sorted)
    }
}

fun main() {
    val input = readFileAsString("src/main/resources/2026/input_day_02.txt")
    println(Day02().partOne(input))
    println(Day02().partTwo(input))

}