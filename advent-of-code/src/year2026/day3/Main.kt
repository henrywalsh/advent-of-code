package year2026.day3

import year2026.day2.FulminatingFarmlandSolver
import kotlin.time.measureTime

fun main() {
    val filePath = "src/year2026/day3/input/puzzle.txt"

    var answerPartOne: Int = 0
    val timePartOne = measureTime {
        val foggyForestSolver = FoggyForestSolver()
        answerPartOne = foggyForestSolver.solvePartOne(filePath)
    }
    println("partOne: answer $answerPartOne, time $timePartOne")

    var answerPartTwo: Int = 0
    val timePartTwo = measureTime {
        val foggyForestSolver = FoggyForestSolver()
        answerPartTwo = foggyForestSolver.solvePartTwo(filePath)
    }
    println("partTwo: answer $answerPartTwo, time $timePartTwo")
}