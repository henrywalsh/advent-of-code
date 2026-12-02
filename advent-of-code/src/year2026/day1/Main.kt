package year2026.day1

import kotlin.time.measureTime

fun main() {
    val filePath = "src/year2026/day1/input/puzzleInput.txt"

    var answerPartOne: Int = 0
    val timePartOne = measureTime {
        val dustyShedSolver = DustyShedSolver()
        answerPartOne = dustyShedSolver.solvePartOne(filePath)
    }
    println("partOne: answer $answerPartOne, time $timePartOne")

    var answerPartTwo: Int = 0
    val timePartTwo = measureTime {
        val dustyShedSolver = DustyShedSolver()
        answerPartTwo = dustyShedSolver.solvePartTwo(filePath)
    }
    println("partTwo: answer $answerPartTwo, time $timePartTwo")
}