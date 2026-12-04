package com.jonivan.aoc.y2026

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString

class Day03: Solution<String>() {

    override fun partOne(input: String): Any {
        val forest = input.lines().filter { it.isNotEmpty() }
        val rows = forest.size
        val cols = forest[0].length
        var squares = 0

        for (y in 0 until rows - 1) {
            for (x in 0 until cols - 1) {
                if (forest[y][x] == '#') {
                    squares += (1 until minOf(rows - y, cols - x)).count { s ->
                        forest[y + s][x] == '#' &&
                        forest[y][x + s] == '#' &&
                        forest[y + s][x + s] == '#'
                    }
                }
            }
        }

        return squares
    }

    override fun partTwo(input: String): Any {
        val forest = input.lines().filter { it.isNotEmpty() }
        val rows = forest.size
        val cols = forest[0].length
        var squares = 0

        for (y in 0 until rows - 1) {
            for (x in 0 until cols - 1) {
                if (forest[y][x] == '#') {
                    squares += (1 until minOf(rows - y, cols - x)).count { s ->
                        forest[y + s][x] == '#' &&
                                forest[y][x + s] == '#' &&
                                forest[y + s][x + s] == '#'
                    }
                }
            }
        }


        return squares
    }
}

fun main() {
    val input = readFileAsString("src/main/resources/2026/input_day_03.txt")
    val day = Day03()
    day.solvePart1(input)
//    day.solvePart2(input)
}