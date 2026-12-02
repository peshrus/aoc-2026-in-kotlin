package com.adventofcode

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day1Test {
    @Test
    fun multiply3MostCommonIds() {
        // ARRANGE
        val day1 = Day1()

        // ACT
        val actual = day1.multiply3MostCommonIds(
            listOf(
                57,
                57,
                55,
                57,
                76,
                78,
                57,
                45,
                43,
                78,
                43,
                76,
                43,
                78,
                57,
                45,
                57,
                76,
                43,
                43,
                76
            )
        )

        // ASSERT
        assertEquals(186276, actual)

        // 39288496
        println(
            day1.multiply3MostCommonIds(
                Day1Test::class.java.classLoader.getResource("day1.txt")!!.readText().split("\n").map { it.toInt() })
        )
    }

    @Test
    fun multiply3LeastCommonIds() {
        // ARRANGE
        val day1 = Day1()

        // ACT
        val actual = day1.multiply3LeastCommonIds(
            listOf(
                57,
                57,
                55,
                57,
                76,
                78,
                57,
                45,
                43,
                78,
                43,
                76,
                43,
                78,
                57,
                45,
                57,
                76,
                43,
                43,
                76
            )
        )

        // ASSERT
        assertEquals(193050, actual)

        // 102181716
        println(
            day1.multiply3LeastCommonIds(
                Day1Test::class.java.classLoader.getResource("day1.txt")!!.readText().split("\n").map { it.toInt() })
        )
    }
}