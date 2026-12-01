fun main() {
    val countIds = { lines: List<String> ->
        lines.map(String::toInt)
            .groupingBy { it }
            .eachCount()
            .entries
    }

    fun List<Map.Entry<Int, Int>>.multiplyThree() = take(3).map { it.key }.fold(1, Int::times)

    val partOne = partOne@{ lines: List<String> ->
        countIds(lines).sortedByDescending { it.value }.multiplyThree()
    }

    val partTwo = partTwo@{ lines: List<String> ->
        countIds(lines).sortedBy { it.value }.multiplyThree()
    }

    val testInput = readInputLines(true)
    checkEquals(partOne(testInput), 186276)
    checkEquals(partTwo(testInput), 193050)

    val input = readInputLines()
    println("Part one: ${partOne(input)}")
    println("Part two: ${partTwo(input)}")
}
