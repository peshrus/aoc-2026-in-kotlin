package com.adventofcode

class Day4 {
    fun calcFewestNumberOfInstructions(barcodes: String): Int {
        val barcodesArray = barcodes.split("\n").map { it.toCharArray() }.toTypedArray()
        var num = 0

        barcodesArray.forEach { barcode ->
            num += calcFewestNumberOfInstructions(barcode)
        }

        return num
    }

    private fun calcFewestNumberOfInstructions(barcode: CharArray): Int {
        val barcodeLength = barcode.size

        for (numOfInstructions in 1..barcodeLength) {
            val sequenceOfInstructions = CharArray(numOfInstructions) { '?' }
            var found = true

            for (i in barcode.indices) {
                val color = barcode[i]
                if (color == '?') {
                    continue
                }

                val colorPos = i % numOfInstructions
                if (sequenceOfInstructions[colorPos] == '?') {
                    sequenceOfInstructions[colorPos] = color
                } else if (sequenceOfInstructions[colorPos] != color) {
                    found = false
                    break
                }
            }

            if (found) {
                return numOfInstructions
            }
        }

        return barcodeLength
    }
}
