package year2026.day3

import java.io.File
import kotlin.math.min

class FoggyForestSolver {
    fun solvePartOne(filePath: String): Int {
        val forest = mutableListOf<String>()

        val inputStream = File(filePath).inputStream()
        inputStream.bufferedReader().forEachLine {
            forest.add(it)
        }

        var squares = 0

        for (i in 0..<forest.size) {
            for (j in 0..<forest[i].length) {
                if (forest[i][j] != '#') {
                    continue
                }

                val maxSquareSize = min(forest.size - i, forest[i].length - j)

                for (k in 1..<maxSquareSize) {
                    if (forest[i][j + k] == '#' && forest[i + k][j] == '#' && forest[i + k][j + k] == '#') {
                        squares++
                    }
                }
            }
        }

        return squares
    }

    fun solvePartTwo(filePath: String): Int {
        val forest = mutableListOf<String>()

        val inputStream = File(filePath).inputStream()
        inputStream.bufferedReader().forEachLine {
            forest.add(it)
        }

        var squares = 0

        for (row in 0..<forest.size) {
            for (col in 0..<forest[row].length) {
                if (forest[row][col] != '#') {
                    continue
                }

                for (nextRow in row..<forest.size) {
                    for (nextCol in (col + 1)..<forest[row].length) {
                        if (nextRow == row && nextCol == col) {
                            continue
                        }

                        if (forest[nextRow][nextCol] == '#') {
                            val moveA = nextCol - col
                            val moveB = nextRow - row

                            if (nextRow + moveA >= forest.size || nextCol - moveB < 0
                                || row + moveA >= forest.size || col - moveB < 0) {
                                continue
                            }

                            if (forest[nextRow + moveA][nextCol - moveB] == '#'
                                && forest[row + moveA][col - moveB] == '#') {
                                squares++
                            }
                        }
                    }
                }
            }
        }

        return squares
    }
}