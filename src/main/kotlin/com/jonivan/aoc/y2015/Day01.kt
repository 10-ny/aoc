package com.jonivan.aoc.y2015

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils
import io.github.oshai.kotlinlogging.KotlinLogging

private val logger = KotlinLogging.logger {}

class Day01: Solution<String> () {
    override fun partOne(input: String): Any {
        var count = 0

        input.forEach {
            logger.info { "Char: $it" }
            if (it == '(') count++
            else count--
        }
        return count
    }

    override fun partTwo(input: String): Any {
        var count = 0
        val basementPosition = input.forEachIndexed lit@{ index, ch ->
            if (ch == '(') count++
            else count--
            if (count == -1) return index +1
        }
        return basementPosition
    }
}


fun main() {
    val input = InputUtils.readFileAsString("src/main/resources/2015/day_01.txt")

    val day = Day01()
    day.solvePart1(input)
    day.solvePart2(input)
}
