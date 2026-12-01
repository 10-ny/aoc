package com.jonivan.aoc.y2015

import com.jonivan.aoc.base.Solution
import com.jonivan.aoc.utils.InputUtils.Companion.readFileAsString

class Day02: Solution<String>() {

    override fun partOne(input: String): Any {
        return input.lines().sumOf {
            val result = it.split("x")
            val l = result[0].toInt()
            val w = result[1].toInt()
            val h = result[2].toInt()

            val smallestSide = listOf(l*w, w*h, h*l).min()

            (2*l*w) + (2*w*h) + (2*h*l) + smallestSide
        }
    }

    override fun partTwo(input: String): Any {
        return input.lines().sumOf {
            val result = it.split("x")
            val l = result[0].toInt()
            val w = result[1].toInt()
            val h = result[2].toInt()

            val min2 = listOf(l, w, h).sorted().take(2)


            val ribbonWrap = (min2[0]*2) + (min2[1]*2)
            println(ribbonWrap)
            val bowLength = l*w*h
            bowLength + ribbonWrap
        }
    }
}

fun main() {
    val input = readFileAsString("src/main/resources/2015/day_02.txt")
    val day02 = Day02()
//    day02.solvePart1(input)
    day02.solvePart2(input)
}