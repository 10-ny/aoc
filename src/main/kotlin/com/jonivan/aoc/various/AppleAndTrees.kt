package com.jonivan.aoc.various

fun countApplesAndOranges(s: Int, t: Int, a: Int, b: Int, apples: Array<Int>, oranges: Array<Int>): Unit {
    // Write your code here
    var applesOnHouse = 0
    for (apple in apples) {
        if (IntRange(s, t).contains(apple + a)) {
            applesOnHouse++
        }
    }

    var orangesOnHouse = 0
    for (orange in oranges) {
        if (IntRange(s, t).contains(orange + b)) {
            orangesOnHouse++
        }
    }

    println(applesOnHouse)
    println(orangesOnHouse)
}


fun main() {
    countApplesAndOranges(2, 3, 1, 5, arrayOf(2), arrayOf(-2))
}
