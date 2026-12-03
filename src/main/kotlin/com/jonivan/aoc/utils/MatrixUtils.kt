package com.jonivan.aoc.utils

import kotlin.math.abs

data class Point(val row: Int, val col: Int) {
    operator fun plus(other: Point) = Point(row + other.row, col + other.col)
    operator fun minus(other: Point) = Point(row - other.row, col - other.col)
    operator fun times(factor: Int) = Point(row * factor, col * factor)
    operator fun plus(direction: Direction) = this + direction.delta

    fun manhattan(other: Point) = abs(row - other.row) + abs(col - other.col)

    fun neighbors(diagonals: Boolean = false): List<Point> =
        (if (diagonals) Direction.entries else Direction.orthogonal).map { this + it }
}

enum class Direction(val delta: Point) {
    UP(Point(-1, 0)),
    UP_RIGHT(Point(-1, 1)),
    RIGHT(Point(0, 1)),
    DOWN_RIGHT(Point(1, 1)),
    DOWN(Point(1, 0)),
    DOWN_LEFT(Point(1, -1)),
    LEFT(Point(0, -1)),
    UP_LEFT(Point(-1, -1)),
    ;

    // entries are ordered clockwise, so turning is just an offset in the list
    fun turnRight() = entries[(ordinal + 2) % entries.size]
    fun turnLeft() = entries[(ordinal + entries.size - 2) % entries.size]
    fun opposite() = entries[(ordinal + 4) % entries.size]

    companion object {
        val orthogonal = listOf(UP, RIGHT, DOWN, LEFT)
        val diagonal = listOf(UP_RIGHT, DOWN_RIGHT, DOWN_LEFT, UP_LEFT)

        fun fromChar(c: Char): Direction = when (c) {
            '^', 'U', 'N' -> UP
            '>', 'R', 'E' -> RIGHT
            'v', 'D', 'S' -> DOWN
            '<', 'L', 'W' -> LEFT
            else -> error("Unknown direction '$c'")
        }
    }
}

class Grid<T>(cells: List<List<T>>) {
    private val cells: MutableList<MutableList<T>> = cells.map { it.toMutableList() }.toMutableList()

    val rows: Int = cells.size
    val columns: Int = cells.firstOrNull()?.size ?: 0

    init {
        require(cells.all { it.size == columns }) { "All rows must have the same length ($columns)" }
    }

    operator fun get(point: Point): T = cells[point.row][point.col]
    operator fun get(row: Int, col: Int): T = cells[row][col]
    operator fun set(point: Point, value: T) {
        cells[point.row][point.col] = value
    }
    operator fun set(row: Int, col: Int, value: T) {
        cells[row][col] = value
    }
    operator fun contains(point: Point) = point.row in 0..<rows && point.col in 0..<columns

    fun getOrNull(point: Point): T? = if (point in this) this[point] else null
    fun getOrDefault(point: Point, default: T): T = getOrNull(point) ?: default

    fun row(index: Int): List<T> = cells[index].toList()
    fun column(index: Int): List<T> = cells.map { it[index] }
    fun rows(): List<List<T>> = cells.map { it.toList() }
    fun columns(): List<List<T>> = (0..<columns).map { column(it) }

    fun points(): Sequence<Point> = sequence {
        for (r in 0..<rows) for (c in 0..<columns) yield(Point(r, c))
    }

    fun entries(): Sequence<Pair<Point, T>> = points().map { it to this[it] }

    fun neighbors(point: Point, diagonals: Boolean = false): List<Point> =
        point.neighbors(diagonals).filter { it in this }

    fun find(value: T): Point? = points().firstOrNull { this[it] == value }
    fun findAll(value: T): List<Point> = points().filter { this[it] == value }.toList()
    fun findAll(predicate: (T) -> Boolean): List<Point> = points().filter { predicate(this[it]) }.toList()
    fun count(predicate: (T) -> Boolean): Int = points().count { predicate(this[it]) }

    /** Walks from [start] (exclusive) in [direction] until leaving the grid. */
    fun ray(start: Point, direction: Direction): Sequence<Point> =
        generateSequence(start + direction) { it + direction }.takeWhile { it in this }

    fun <R> map(transform: (T) -> R): Grid<R> = Grid(cells.map { row -> row.map(transform) })
    fun <R> mapIndexed(transform: (Point, T) -> R): Grid<R> =
        Grid(cells.mapIndexed { r, row -> row.mapIndexed { c, v -> transform(Point(r, c), v) } })

    fun transpose(): Grid<T> = Grid(columns())
    fun rotateClockwise(): Grid<T> = Grid(columns().map { it.reversed() })
    fun rotateCounterClockwise(): Grid<T> = Grid(columns().reversed())
    fun flipHorizontal(): Grid<T> = Grid(cells.map { it.reversed() })
    fun flipVertical(): Grid<T> = Grid(cells.reversed())

    fun copy(): Grid<T> = Grid(cells)

    override fun equals(other: Any?) = other is Grid<*> && cells == other.cells
    override fun hashCode() = cells.hashCode()
    override fun toString() = cells.joinToString("\n") { it.joinToString("") }

    companion object {
        /** One character per cell, e.g. `#..#\n.##.` */
        fun of(input: String): Grid<Char> = of(input) { it }

        fun <T> of(input: String, transform: (Char) -> T): Grid<T> =
            Grid(input.trimEnd().lines().map { line -> line.map(transform) })

        /** Cells separated by [delimiter], e.g. `of("1 2  3\n4 5  6", Regex("\\s+")) { it.toInt() }` */
        fun <T> of(input: String, delimiter: Regex, transform: (String) -> T): Grid<T> =
            Grid(
                input.trimEnd().lines().map { line ->
                    line.trim().split(delimiter).filter { it.isNotEmpty() }.map(transform)
                },
            )

        fun <T> of(rows: Int, columns: Int, init: (Point) -> T): Grid<T> =
            Grid(List(rows) { r -> List(columns) { c -> init(Point(r, c)) } })

        /** Several grids separated by blank lines. */
        fun many(input: String): List<Grid<Char>> = many(input) { it }

        fun <T> many(input: String, transform: (Char) -> T): List<Grid<T>> =
            input.trim().split(Regex("\\n\\s*\\n")).map { of(it, transform) }

        fun <T> many(input: String, delimiter: Regex, transform: (String) -> T): List<Grid<T>> =
            input.trim().split(Regex("\\n\\s*\\n")).map { of(it, delimiter, transform) }
    }
}
