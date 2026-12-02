package year2026.day2

import java.io.File
import java.io.InputStream

class FulminatingFarmlandSolver {
    fun solvePartOne(filePath: String): Int {
        val map = mapOf(
            'r' to 1,
            'o' to 2,
            'y' to 3,
            'g' to 4,
            'b' to 5,
            'v' to 6
        )

        var cur = 1
        var move: Int
        var ans = 0

        val inputStream: InputStream = File(filePath).inputStream()
        inputStream.bufferedReader().forEachLine {
            for (instruction in it) {
                move = map.getOrDefault(instruction, 0)

                ans += if (move == cur) {
                    6
                } else if (move > cur) {
                    move - cur
                } else { // next move has a lower value
                    6 - cur + move
                }

                cur = move
            }
        }

        return ans
    }

    fun solvePartTwo(filePath: String): Int {
        val roygbv = "roygbv"
        val map = mutableMapOf<Char, Int>()

        val inputStream: InputStream = File(filePath).inputStream()
        inputStream.bufferedReader().forEachLine {
            for (instruction in it) {
                map[instruction] = map.getOrDefault(instruction, 0) + 1
            }
        }

        var cur = 0
        var move: Char
        val visited = mutableSetOf<Char>()
        var ans = 0

        while (visited.size != 6) {
            for (i in 6 downTo 1) {
                move = roygbv[(cur + i) % 6]

                if (map.getOrDefault(move, 0) == 0) {
                    visited.add(move)
                }

                if (visited.contains(move)) {
                    continue
                }

                ans += i
                ans += 6 * (map.getOrDefault(move, 0) - 1)

                visited.add(move)
                cur = (cur + i) % 6

                break
            }
        }

        return ans
    }
}