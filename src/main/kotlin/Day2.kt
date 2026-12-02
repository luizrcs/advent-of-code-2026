fun main() {
    val waypoints = "oygbvr"
    val indexByWaypoint = waypoints.withIndex().associate { (index, waypoint) -> waypoint to index }

    fun distance(colors: String): Int {
        var waypointIndex = 0
        for (color in colors) {
            while (waypoints[waypointIndex % waypoints.length] != color) waypointIndex++
            waypointIndex++
        }
        return waypointIndex
    }

    val partOne = partOne@{ line: String -> distance(line) }
    val partTwo = partTwo@{ line: String ->
        val sortedLine = line.toCharArray()
            .sortedByDescending { color -> indexByWaypoint.getValue(color) }
            .joinToString("")
        distance(sortedLine)
    }

    val testInput1 = readInputLines(true, 1)
    checkEquals(partOne(testInput1[0]), 11)
    checkEquals(partOne(testInput1[1]), 30)
    checkEquals(partOne(testInput1[2]), 35)

    val testInput2 = readInputLines(true, 2)
    checkEquals(partTwo(testInput2[0]), 32)
    checkEquals(partTwo(testInput2[1]), 33)
    checkEquals(partTwo(testInput2[2]), 55)
    checkEquals(partTwo(testInput2[3]), 103)

    val input = readInput()
    println("Part one: ${partOne(input)}")
    println("Part two: ${partTwo(input)}")
}
