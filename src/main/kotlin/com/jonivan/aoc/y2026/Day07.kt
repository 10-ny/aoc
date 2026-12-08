package com.jonivan.aoc.y2026

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsListString
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString
import java.awt.Point

class Day07: Solution<List<String>>() {

    private fun process(instructions: List<String>, line: String): Pair<Int, Int> {
        println("line: $line")

        if (line.contains("from")) {
            println("FROM -----")
            val destination = line.substringAfter("from ")
            val pair = line.substringAfter("is ").substringBefore(" ").split(",").map { it.toInt() }
            println("pair: $pair, destination: $destination")

            val finalDestination = instructions.find { it.startsWith("$destination ") }!!
            val pairDestination = process(instructions, finalDestination)

            return Pair(pair[0] + pairDestination.first, pair[1] + pairDestination.second)
        }

        if (line.contains("is between")) {
            println("BETWEEN -----")
            val destinations = line.substringAfter("is between ").split(" and ")

            println("Destinations: $destinations")

            println("first: ${destinations.first()}")
            val firstDestination = instructions.find { it.startsWith("${destinations.first()} ") }!!
            val firstPair = process(instructions, firstDestination)

            println("firstPair: $firstPair")

            println("second: ${destinations.last()}")
            val secondDestination = instructions.find { it.startsWith("${destinations.last()} ") }!!
            val secondPair = process(instructions, secondDestination)

            println("secondPair: $secondPair")

            val firstBet = (firstPair.first + secondPair.first)/2
            val secondBet = (firstPair.second + secondPair.second)/2

            return Pair(firstBet, secondBet)
        }

        val pair = line.substringAfter("is at ").split(",").map { it.toInt() }
        println("is at: $pair")
        return pair[0] to pair[1]
    }


    override fun partOne(input: List<String>): Unit {
        println("Part one: ${process(input, input.find { it.contains("SHOVEL") }!!)}")
    }

    override fun partTwo(input: List<String>): Any {
        TODO("Not yet implemented")
    }
}

fun main() {
    val input = readFileAsListString("src/main/resources/2026/input_day_07.txt")
    val day = Day07()
    day.solvePart1(input)
//    day.solvePart2(input)
}