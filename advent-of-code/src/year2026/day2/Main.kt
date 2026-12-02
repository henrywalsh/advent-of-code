package year2026.day2

import kotlin.time.measureTime

fun main() {
    val filePath = "src/year2026/day2/input/puzzleInput.txt"

    var answerPartOne: Int = 0
    val timePartOne = measureTime {
        val fulminatingFarmlandSolver = FulminatingFarmlandSolver()
        answerPartOne = fulminatingFarmlandSolver.solvePartOne(filePath)
    }
    println("partOne: answer $answerPartOne, time $timePartOne")

    var answerPartTwo: Int = 0
    val timePartTwo = measureTime {
        val fulminatingFarmlandSolver = FulminatingFarmlandSolver()
        answerPartTwo = fulminatingFarmlandSolver.solvePartTwo(filePath)
    }
    println("partTwo: answer $answerPartTwo, time $timePartTwo")
}