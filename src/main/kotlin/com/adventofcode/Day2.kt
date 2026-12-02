package com.adventofcode

import kotlin.math.abs

class Day2 {
    fun calcProgramDistance(program: String): Int {
        var totalDistance = 0

        program.toCharArray()
            .map { nextColor -> WAYPOINTS.getValue(nextColor) }
            .forEach { nextPosition ->
                var diff = nextPosition - totalDistance % WAYPOINTS.size
                if (diff <= 0) {
                    diff = WAYPOINTS.size - abs(diff)
                }

                totalDistance += diff
            }

        return totalDistance
    }

    fun calcFurthestProgramDistance(program: String): Int {
        var totalDistance = 0

        program.toCharArray()
            .map { nextColor -> WAYPOINTS.getValue(nextColor) }
            .sortedWith { pos1, pos2 ->
                if (pos1 == 0) {
                    -1
                } else if (pos2 == 0) {
                    1
                } else {
                    pos2.compareTo(pos1)
                }
            }
            .forEach { nextPosition ->
                var diff = nextPosition - totalDistance % WAYPOINTS.size
                if (diff <= 0) {
                    diff = WAYPOINTS.size - abs(diff)
                }

                totalDistance += diff
            }

        return totalDistance
    }

    private companion object {
        private val WAYPOINTS: Map<Char, Int> = "roygbv"
            .toCharArray()
            .mapIndexed { index, ch -> Pair(ch, index) }
            .toMap()
    }
}