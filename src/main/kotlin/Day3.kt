import kotlin.math.*

fun main() {
    val partOne = partOne@{ lines: List<String> ->
        var count = 0

        lines.forEachIndexed row@{ i, line ->
            line.forEachIndexed column@{ j, char ->
                if (char != '#') return@column

                val maxDeltaX = line.length - j - 1
                val maxDeltaY = lines.size - i - 1
                val maxDelta = min(maxDeltaX, maxDeltaY)

                for (delta in 1 .. maxDelta) {
                    if (
                        lines[i + delta][j + delta] == '#'
                        && lines[i][j + delta] == '#'
                        && lines[i + delta][j] == '#'
                    ) {
                        count++
                    }
                }
            }
        }

        count
    }

    val partTwo = partTwo@{ lines: List<String> ->
        var count = 0

        lines.forEachIndexed row@{ i, line ->
            line.forEachIndexed column@{ j, char ->
                if (char != '#') return@column

                val maxDeltaX = line.length - j - 1
                val maxDeltaY = lines.size - i - 1
                val maxDelta = max(maxDeltaX, maxDeltaY)

                fun check(x: Int, y: Int) =
                    (x >= 0 && x < line.length) && (y >= 0 && y < lines.size) && (lines[y][x] == '#')

                for (deltaY in 0 .. maxDelta) {
                    for (deltaX in 1 .. maxDelta) {
                        val delta = (deltaY.pow(2) + deltaX.pow(2)).sqrt()
                        if (delta > maxDelta) continue

                        if (
                            check(j + deltaX, i + deltaY)
                            && check(j + deltaX - deltaY, i + deltaY + deltaX)
                            && check(j - deltaY, i + deltaX)
                        ) {
                            count++
                        }
                    }
                }
            }
        }

        count
    }

    fun chunkTest(lines: List<String>) = lines.joinToString("\n").split("\n\n").map { it.lines() }

    val testInput1 = chunkTest(readInputLines(true, 1))
    (0 ..< 4).forEach { checkEquals(partOne(testInput1[it]), 1) }
    (4 ..< 8).forEach { checkEquals(partOne(testInput1[it]), 2) }
    checkEquals(partOne(testInput1[8]), 5)
    checkEquals(partOne(testInput1[9]), 30)

    val testInput2 = chunkTest(readInputLines(true, 2))
    (0 ..< 4).forEach { checkEquals(partTwo(testInput2[it]), 1) }
    (4 ..< 6).forEach { checkEquals(partTwo(testInput2[it]), 6) }
    checkEquals(partTwo(testInput2[6]), 5)
    checkEquals(partTwo(testInput2[7]), 196)

    val input = readInputLines()
    println("Part one: ${partOne(input)}")
    println("Part two: ${partTwo(input)}")
}
