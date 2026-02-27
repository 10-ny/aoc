package com.jonivan.aoc.various


fun kangaroo(x1: Int, v1: Int, x2: Int, v2: Int): String {
    if (x2 > x1 && v2 > v1) return "NO"

    var firstK = x1
    var secondK = x2

    while (firstK <= secondK) {
        println("x1: $firstK x2: $secondK")
        if (firstK == secondK) {
            return "YES"
        }
        firstK += v1
        secondK += v2
        println("x1: $firstK x2: $secondK")
    }
    return "NO"
}

fun main() {
    println(kangaroo(1408 ,6689, 6730, 4028))
}

