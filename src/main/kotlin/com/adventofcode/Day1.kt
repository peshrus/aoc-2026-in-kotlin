package com.adventofcode

class Day1 {
    fun multiply3MostCommonIds(ids: List<Int>): Int = ids.groupingBy { it }
        .eachCount()
        .asSequence()
        .sortedByDescending { (_, count) -> count }
        .take(3)
        .map { (id, _) -> id }
        .reduce { acc, id -> acc * id }

    fun multiply3LeastCommonIds(ids: List<Int>): Int = ids.groupingBy { it }
        .eachCount()
        .asSequence()
        .sortedBy { (_, count) -> count }
        .take(3)
        .map { (id, _) -> id }
        .reduce { acc, id -> acc * id }
}
