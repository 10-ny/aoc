package com.jonivan.aoc.various

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class KangarooTest {

    @ParameterizedTest
    @CsvSource("""
        0,3,4,2,YES
    """)
    fun `should get the correct answer`(
        x1: Int, v1: Int, x2: Int, v2: Int, answer: String,
    ) {
        val response = kangaroo(x1, v1, x2, v2)
        assertEquals(answer, response)
    }
}