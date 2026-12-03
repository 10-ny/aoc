package com.jonivan.aoc.utils

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class GridTest {

    private val input = """
        #..
        .S#
        ...
    """.trimIndent()

    @Test
    fun `should parse a char grid`() {
        val grid = Grid.of(input)
        assertEquals(3, grid.rows)
        assertEquals(3, grid.columns)
        assertEquals('S', grid[1, 1])
        assertEquals(Point(1, 1), grid.find('S'))
        assertEquals(listOf(Point(0, 0), Point(1, 2)), grid.findAll('#'))
        assertEquals(input, grid.toString())
    }

    @Test
    fun `should parse a delimited number grid`() {
        val grid = Grid.of(" 1  2 3\n10 20 30\n", Regex("\\s+")) { it.toInt() }
        assertEquals(listOf(1, 2, 3), grid.row(0))
        assertEquals(listOf(3, 30), grid.column(2))
    }

    @Test
    fun `should parse several grids separated by blank lines`() {
        val grids = Grid.many("1 2\n3 4\n\n5 6\n7 8", Regex(" ")) { it.toInt() }
        assertEquals(2, grids.size)
        assertEquals(8, grids[1][1, 1])
    }

    @Test
    fun `should reject ragged rows`() {
        assertThrows<IllegalArgumentException> { Grid.of("ab\nc") }
    }

    @Test
    fun `should handle bounds and neighbors`() {
        val grid = Grid.of(input)
        assertFalse(Point(-1, 0) in grid)
        assertNull(grid.getOrNull(Point(3, 0)))
        assertEquals(2, grid.neighbors(Point(0, 0)).size)
        assertEquals(8, grid.neighbors(Point(1, 1), diagonals = true).size)
        assertEquals(listOf(Point(1, 2)), grid.ray(Point(1, 1), Direction.RIGHT).toList())
    }

    @Test
    fun `should transform grids`() {
        val grid = Grid.of("ab\ncd")
        assertEquals("ca\ndb", grid.rotateClockwise().toString())
        assertEquals("bd\nac", grid.rotateCounterClockwise().toString())
        assertEquals("ac\nbd", grid.transpose().toString())
        assertEquals("ba\ndc", grid.flipHorizontal().toString())
        assertEquals("cd\nab", grid.flipVertical().toString())
    }

    @Test
    fun `should mutate only the copy`() {
        val grid = Grid.of("ab\ncd")
        val copy = grid.copy()
        copy[Point(0, 0)] = 'z'
        assertEquals('a', grid[0, 0])
        assertEquals('z', copy[0, 0])
    }

    @Test
    fun `should turn directions`() {
        assertEquals(Direction.RIGHT, Direction.UP.turnRight())
        assertEquals(Direction.LEFT, Direction.UP.turnLeft())
        assertEquals(Direction.DOWN, Direction.UP.opposite())
        assertTrue(Direction.orthogonal.map { it.turnRight().turnLeft() } == Direction.orthogonal)
    }
}
