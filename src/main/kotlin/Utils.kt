@file:Suppress("NOTHING_TO_INLINE")

import java.nio.file.*
import kotlin.io.path.*

val dayRegex = "Day(\\d+)Kt".toRegex()
val inputDir = Path("input")

fun dayPath(test: Boolean, index: Int?): Path {
    val className = Throwable().stackTrace[1].className
    val (day) = dayRegex.find(className)?.destructured ?: error("$className doesn't follow the naming convention")
    val fileName = if (test) "day_${day}_test" else "day_$day"
    val suffix = if (index != null) "_$index" else ""
    return (inputDir / "$fileName$suffix.txt").apply { if (!exists()) writeText("") }
}

inline fun readInput(test: Boolean = false, index: Int? = null) = dayPath(test, index).readText().trim()
inline fun readInputLines(test: Boolean = false, index: Int? = null) =
    dayPath(test, index).readLines().map { it.trim() }

fun checkEquals(value: Any, expected: Any) =
    check((value == Unit && expected == 0) || "$value" == "$expected") { "Expected $expected, got $value" }
