@file:Suppress("UNUSED_PARAMETER")

fun main() {
    val partOne = partOne@{ lines: List<String> -> }
    val partTwo = partTwo@{ lines: List<String> -> }

	val testInput1 = readInputLines(true, 1)
	checkEquals(partOne(testInput1), 0)

	val testInput2 = readInputLines(true, 2)
	checkEquals(partOne(testInput2), 0)

    val input = readInputLines()
    println("Part one: ${partOne(input)}")
    println("Part two: ${partTwo(input)}")
}
