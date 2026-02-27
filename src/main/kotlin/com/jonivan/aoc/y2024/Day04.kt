package com.jonivan.aoc.y2024

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString

class Day04: Solution<String>() {

    private val directions = arrayOf(
        Pair(0, 1),   // Right
        Pair(0, -1),  // Left
        Pair(1, 0),   // Down
        Pair(-1, 0),  // Up
        Pair(1, 1),   // Down-Right Diagonal
        Pair(-1, -1), // Up-Left Diagonal
        Pair(1, -1),  // Down-Left Diagonal
        Pair(-1, 1)   // Up-Right Diagonal
    )

    private fun searchWordInGrid(grid: Array<CharArray>, word: String): Int {
        val rows = grid.size
        val cols = grid[0].size

        fun isValid(x: Int, y: Int) = x in 0 until rows && y in 0 until cols

        fun searchFrom(x: Int, y: Int, dx: Int, dy: Int): Boolean {
            for (i in word.indices) {
                val newX = x + i * dx
                val newY = y + i * dy
                if (!isValid(newX, newY) || grid[newX][newY] != word[i]) {
                    return false
                }
            }
            return true
        }

        var count = 0
        for (i in grid.indices) {
            for (j in grid[i].indices) {
                if (grid[i][j] == word[0]) {  // Start searching if first letter matches
                    for ((dx, dy) in directions) {
                        if (searchFrom(i, j, dx, dy)) {
                            count++
                        }
                    }
                }
            }
        }

        return count
    }

    override fun partOne(input: String): Any {
        val matrix = input.lines().map { it.toCharArray() }

        val occurrences = searchWordInGrid(matrix.toTypedArray(), "XMAS")

        return occurrences
    }

    private fun List<String>.safeAt(x: Int, y: Int): Char =
        if (y in indices && x in this[y].indices) this[y][x] else ' '


    override fun partTwo(input: String): Any {
        val matrix = input.lines().map { it }
        val corners = listOf(-1 to -1, -1 to 1, 1 to 1, 1 to -1)

        return matrix.flatMapIndexed { y, row ->
            row.mapIndexed { x, c ->
                if (c == 'A') {
                    corners
                        .map { (dx, dy) -> matrix.safeAt(x + dx, y + dy) }
                        .joinToString("") in setOf("MMSS", "MSSM", "SSMM", "SMMS")
                } else false
            }
        }.count { it }
    }
}


fun main() {
    val input = readFileAsString("src/main/resources/2024/input_day_04.txt")
    val day = Day04()
    day.solvePart1(input)
    day.solvePart2(input)
}