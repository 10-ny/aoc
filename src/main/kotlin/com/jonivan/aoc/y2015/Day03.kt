package com.jonivan.aoc.y2015

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString

class Day3 : Solution<String>() {
    override fun partOne(input: String): Any {
        input.map { i ->



            println("Something $i")


        }
        return "null"
    }

    override fun partTwo(input: String): Any {
        TODO("Not yet implemented")
    }
}

fun main() {
    val input = readFileAsString("src/main/resources/2015/day_03.txt")
    Day3().partOne(input)
}

