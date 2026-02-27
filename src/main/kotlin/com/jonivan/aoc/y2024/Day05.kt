package com.jonivan.aoc.y2024

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString
import com.jonivan.aoc.y2021.order

class Day05: Solution<String>() {


    private fun getMiddlePage(pages: List<Int>): Int {
        val middleIndex = pages.size / 2
        return pages[middleIndex]
    }

    override fun partOne(input: String): Any {
        val sp = input.split("\n\n")
        val firstPart = sp[0].split("\n")

        val orders = firstPart.map { line ->
            val (f,s) = line.split("|").map { s -> s.toInt() }
            f to s
        }

        val secondPart = sp[1].split("\n")

        val pages = secondPart.map { line -> line.split(",").map { it.toInt() } }

        println(pages)

        pages.forEach { println(getMiddlePage(it))  }

        return ""

    }

    override fun partTwo(input: String): Any {
        TODO("Not yet implemented")
    }

}

fun main() {
    val input = readFileAsString("src/main/resources/2024/input_day_05.txt")
    val day05 = Day05()
    day05.solvePart1(input)
}