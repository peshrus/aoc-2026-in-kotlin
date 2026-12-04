package com.adventofcode

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day3Test {
    @Test
    fun countSquares() {
        // ARRANGE
        val day3 = Day3()

        // ACT
        // 1
        val actual1 = day3.countSquares(
            """
                    #...#
                    .....
                    .....
                    .....
                    #...#
                    """.trimIndent()
        )
        val actual2 = day3.countSquares(
            """
                    .#..#
                    .....
                    .....
                    .#..#
                    .....
                    """.trimIndent()
        )
        val actual3 = day3.countSquares(
            """
                    .....
                    .....
                    .##..
                    .##..
                    .....
                    """.trimIndent()
        )
        val actual4 = day3.countSquares(
            """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                    """.trimIndent()
        )

        // 2
        val actual5 = day3.countSquares(
            """
                    #..#
                    .##.
                    .##.
                    #..#
                    """.trimIndent()
        )
        val actual6 = day3.countSquares(
            """
                    #...#
                    .....
                    ..#.#
                    .....
                    #.#.#
                    """.trimIndent()
        )
        val actual7 = day3.countSquares(
            """
                    #...#..
                    .......
                    ..#...#
                    .......
                    #...#..
                    .......
                    ..#...#
                    """.trimIndent()
        )
        val actual8 = day3.countSquares(
            """
                    .##..
                    .##.#
                    .....
                    #.##.
                    ..##.
                    """.trimIndent()
        )

        // 5
        val actual9 = day3.countSquares(
            """
                    #.#.#
                    .....
                    #.#.#
                    .....
                    #.#.#
                    """.trimIndent()
        )

        // 30
        val actual10 = day3.countSquares(
            """
                    #####
                    #####
                    #####
                    #####
                    #####
                    """.trimIndent()
        )

        // ASERT
        assertEquals(1, actual1)
        assertEquals(1, actual2)
        assertEquals(1, actual3)
        assertEquals(1, actual4)

        assertEquals(2, actual5)
        assertEquals(2, actual6)
        assertEquals(2, actual7)
        assertEquals(2, actual8)

        assertEquals(5, actual9)

        assertEquals(30, actual10)

        // 281
        println(day3.countSquares(Day3Test::class.java.classLoader.getResource("day3.txt")!!.readText()))
    }

    @Test
    fun countSquaresAtAnyRotation() {
        // ARRANGE
        val day3 = Day3()

        // ACT
        // 1
        val actual1 = day3.countSquaresAtAnyRotation(
            """
                    #...#
                    .....
                    .....
                    .....
                    #...#
                    """.trimIndent()
        )
        val actual2 = day3.countSquaresAtAnyRotation(
            """
                    .#...
                    ....#
                    .....
                    #....
                    ...#.
                    """.trimIndent()
        )
        val actual3 = day3.countSquaresAtAnyRotation(
            """
                    ..#..
                    .....
                    #...#
                    .....
                    ..#..
                    """.trimIndent()
        )
        val actual4 = day3.countSquaresAtAnyRotation(
            """
                    ....#..
                    .......
                    #......
                    .......
                    ......#
                    .......
                    ..#....
                    """.trimIndent()
        )

        // 6
        val actual5 = day3.countSquaresAtAnyRotation(
            """
                    #..#..#
                    .......
                    .......
                    #..#..#
                    .......
                    .......
                    #..#..#
                    """.trimIndent()
        )
        val actual6 = day3.countSquaresAtAnyRotation(
            """
                    ..#....
                    ....#..
                    .#....#
                    ...#...
                    #....#.
                    ..#....
                    ....#..
                    """.trimIndent()
        )

        // 5
        val actual9 = day3.countSquaresAtAnyRotation(
            """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                    """.trimIndent()
        )

        // 196
        val actual10 = day3.countSquaresAtAnyRotation(
            """
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    """.trimIndent()
        )

        // ASERT
        assertEquals(1, actual1)
        assertEquals(1, actual2)
        assertEquals(1, actual3)
        assertEquals(1, actual4)

        assertEquals(6, actual5)
        assertEquals(6, actual6)

        assertEquals(5, actual9)

        assertEquals(196, actual10)

        // 944
        println(day3.countSquaresAtAnyRotation(Day3Test::class.java.classLoader.getResource("day3.txt")!!.readText()))
    }
}