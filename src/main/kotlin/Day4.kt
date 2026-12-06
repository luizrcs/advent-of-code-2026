fun main() {
    fun check(line: String, length: Int): Boolean {
        for (i in 0 ..< line.length - length) {
            if (line[i] == '?' || line[i + length] == '?') continue
            if (line[i] != line[i + length]) return false
        }

        return true
    }

    fun findLength(line: String): Int {
        (1 .. line.length).forEach length@{ length ->
            for (i in 1 .. line.length / length) if (!check(line, length * i)) return@length
            return length
        }
        error("No valid length for $line")
    }

    val partOne = partOne@{ lines: List<String> ->
        var sum = 0
        lines.forEach line@{ line -> sum += findLength(line) }
        sum
    }

    val partTwo = partTwo@{ lines: List<String> ->
        val line = lines.joinToString("")
        findLength(line)
    }

    val testInput1 = readInputLines(true, 1)
    checkEquals(partOne(testInput1.slice(0.range())), 3)
    checkEquals(partOne(testInput1.slice(1.range())), 2)
    checkEquals(partOne(testInput1.slice(2.range())), 5)
    checkEquals(partOne(testInput1.slice(3.range())), 4)
    checkEquals(partOne(testInput1.slice(4.range())), 1)
    checkEquals(partOne(testInput1.slice(5.range())), 1)

    val testInput2 = readInputLines(true, 2)
    checkEquals(partTwo(testInput2), 16)

    val input = readInputLines()
    println("Part one: ${partOne(input)}") // 7984
    println("Part two: ${partTwo(input)}") // 1999
}
