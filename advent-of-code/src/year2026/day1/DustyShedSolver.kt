package year2026.day1

import java.io.File
import java.io.InputStream

class DustyShedSolver {
    fun solvePartOne(filePath: String): Int {
        val inputStream: InputStream = File(filePath).inputStream()
        val map = mutableMapOf<Int, Int>()

        inputStream.bufferedReader().forEachLine {
            val num = it.toInt()
            map[num] = map.getOrDefault(num, 0) + 1
        }

        var answer = 1

        for (entry in map.entries
            .sortedByDescending { it.value }
            .subList(0, 3)) {
            answer *= entry.key
        }

        return answer
    }

    fun solvePartTwo(filePath: String): Int {
        val inputStream: InputStream = File(filePath).inputStream()
        val map = mutableMapOf<Int, Int>()

        inputStream.bufferedReader().forEachLine {
            val num = it.toInt()
            map[num] = map.getOrDefault(num, 0) + 1
        }

        var answer = 1

        for (entry in map.entries
            .sortedBy { it.value }
            .subList(0, 3)) {
            answer *= entry.key
        }

        return answer
    }
}