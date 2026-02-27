package com.jonivan.aoc.utils

data class Grid(
    val rows: Int,
    val columns: Int,
    val something: Map<Int, Int>
) {

    fun rows() = rows
    fun columns() = columns

}