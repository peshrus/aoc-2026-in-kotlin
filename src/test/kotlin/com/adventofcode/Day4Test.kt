package com.adventofcode

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day4Test {
    @Test
    fun calcFewestNumberOfInstructions() {
        // ARRANGE
        val day4 = Day4()

        // ACT
        val actual = day4.calcFewestNumberOfInstructions(
            """
                        rgbrgbrgbr
                        ?rv
                        o??v???y
                        ??bg?v??
                        ??b?????
                        ???
                        """.trimIndent()
        )

        // ASSERT
        assertEquals(16, actual)

        // 7995
        println(
            day4.calcFewestNumberOfInstructions(
                Day4Test::class.java.classLoader.getResource("day4.txt")!!.readText()
            )
        )

        // 1813
        println(
            day4.calcFewestNumberOfInstructions(
                Day4Test::class.java.classLoader.getResource("day4.txt")!!.readText().replace("\n", "")
            )
        )
    }
}