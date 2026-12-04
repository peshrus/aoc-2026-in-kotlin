package com.adventofcode

import kotlin.math.abs

class Day3 {
    fun countSquares(map: String): Int {
        val mapArray = map.split("\n").map { it.toCharArray() }.toTypedArray()
        var numOfSquares = 0

        mapArray.forEachIndexed { row, line ->
            val treeColumns = ArrayDeque<Int>()
            line.forEachIndexed { column, treeOrGround ->
                if (treeOrGround.isTree()) {
                    treeColumns.addLast(column)
                }
            }


            while (treeColumns.size > 1) {
                val columnOfLastTreeInRow = treeColumns.removeLast()
                treeColumns.forEach { columnOfTreeInRow ->
                    val length = columnOfLastTreeInRow - columnOfTreeInRow
                    val row2 = row + length
                    if (row2 < mapArray.size && mapArray[row2][columnOfTreeInRow].isTree() && mapArray[row2][columnOfLastTreeInRow].isTree()) {
                        ++numOfSquares
                    }
                }
            }
        }

        return numOfSquares
    }

    fun countSquaresAtAnyRotation(map: String): Int {
        val mapArray = map.split("\n").map { it.toCharArray() }.toTypedArray()
        val squares = mutableSetOf<Square>()

        val treeCoordinates = ArrayDeque<Pair<Int, Int>>()
        mapArray.forEachIndexed { row, line ->
            line.forEachIndexed { column, treeOrGround ->
                if (treeOrGround.isTree()) {
                    treeCoordinates.addLast(Pair(row, column))
                }
            }
        }

        while (treeCoordinates.size > 1) {
            val coordinatesOfLastTreeInRow = treeCoordinates.removeLast()
            treeCoordinates.forEach { coordinatesOfTree ->
                val rowDiff = coordinatesOfLastTreeInRow.first - coordinatesOfTree.first
                val columnDiff = coordinatesOfLastTreeInRow.second - coordinatesOfTree.second

                val row3 = coordinatesOfLastTreeInRow.first - abs(columnDiff)
                val column3 =
                    if (columnDiff > 0) coordinatesOfLastTreeInRow.second + rowDiff else coordinatesOfLastTreeInRow.second - rowDiff

                val row4 = coordinatesOfTree.first - abs(columnDiff)
                val column4 =
                    if (columnDiff > 0) coordinatesOfTree.second + rowDiff else coordinatesOfTree.second - rowDiff

                if (row3 >= 0 && row4 >= 0 && column3 >= 0 && column3 < mapArray[0].size && column4 >= 0 && column4 < mapArray[0].size && mapArray[row3][column3].isTree() && mapArray[row4][column4].isTree()) {
                    squares.add(
                        Square(
                            coordinatesOfLastTreeInRow,
                            coordinatesOfTree,
                            Pair(row3, column3),
                            Pair(row4, column4)
                        )
                    )
                }
            }
        }

        return squares.size
    }

    private fun Char.isTree(): Boolean = this == '#'

    private class Square(
        point1: Pair<Int, Int>,
        point2: Pair<Int, Int>,
        point3: Pair<Int, Int>,
        point4: Pair<Int, Int>
    ) {
        private val coordinates: Set<Pair<Int, Int>> = setOf(point1, point2, point3, point4)

        override fun equals(other: Any?): Boolean {
            if (other !is Square) {
                return false
            }

            return coordinates == other.coordinates
        }

        override fun hashCode(): Int {
            return coordinates.hashCode()
        }
    }
}
