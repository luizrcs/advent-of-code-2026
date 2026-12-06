private enum class Operation(private val block: (String, String) -> String) {
    APPEND({ input, operation -> (input + operation).toInt().toString() }),
    MULTIPLY({ input, operation -> (input.toInt() * (operation.drop(1).toInt())).toString() }),
    DIVIDE({ input, operation -> (input.toInt() / (operation.drop(1).toInt())).toString() }),
    REPLACE({ input, operation ->
        val src = operation.substringBefore("->")
        val dst = operation.substringAfter("->")
        input.replace(src, dst)
    }),
    OCTAL({ input, _ -> input.toInt().toString(8) }),
    BACKSPACE({ input, _ -> if (input.length == 1) "0" else input.dropLast(1) });

    operator fun invoke(input: String, operation: String) = block(input, operation)

    companion object {
        fun trim(string: String) = string.substring(1, string.length - 1)

        fun find(string: String): Operation {
            if (string == "oct") return OCTAL
            if (string == "bksp") return BACKSPACE
            if (string.startsWith("*")) return MULTIPLY
            if (string.startsWith("/")) return DIVIDE
            if (string.contains("->")) return REPLACE
            return APPEND
        }

        fun execute(input: String, operation: String) =
            trim(operation).let { trimmed ->
                val output = find(trimmed)(input, trimmed)
                if (output.length > 4) input else output
            }
    }
}

fun main() {
    val partOne = partOne@{ line: String ->
        val numbers = mutableSetOf(0)
        val ops = line.split(" ")

        repeat(3) {
            for (input in numbers.toList()) {
                for (op in ops) {
                    numbers.add(Operation.execute(input.toString(), op).toInt())
                }
            }
        }

        numbers.sum()
    }

    val partTwo = partTwo@{ line: String ->
        val numbers = mutableSetOf(0)
        var prevNumbers = setOf<Int>()
        val ops = line.split(" ")

        while (numbers.size > prevNumbers.size) {
            prevNumbers = numbers.toSet()
            for (input in numbers.toList()) {
                for (op in ops) {
                    numbers.add(Operation.execute(input.toString(), op).toInt())
                }
            }
        }

        numbers.sum()
    }

    val testInput1 = readInputLines(true, 1)
    fun applyTest1(line: String) =
        line.split(" ")
            .let { ops -> ops.fold("0") { acc, op -> Operation.execute(acc, op) } }

    checkEquals(applyTest1(testInput1[0]), 1)
    checkEquals(applyTest1(testInput1[1]), 2)
    checkEquals(applyTest1(testInput1[2]), 4)
    checkEquals(applyTest1(testInput1[3]), 5)
    checkEquals(applyTest1(testInput1[4]), 8)
    checkEquals(applyTest1(testInput1[5]), 9)
    checkEquals(applyTest1(testInput1[6]), 11)
    checkEquals(applyTest1(testInput1[7]), 13)
    checkEquals(applyTest1(testInput1[8]), 36)
    checkEquals(applyTest1(testInput1[9]), 40)
    checkEquals(applyTest1(testInput1[10]), 49)
    checkEquals(applyTest1(testInput1[11]), 81)
    checkEquals(applyTest1(testInput1[12]), 89)
    checkEquals(applyTest1(testInput1[13]), 99)
    checkEquals(applyTest1(testInput1[14]), 119)
    checkEquals(applyTest1(testInput1[15]), 121)
    checkEquals(applyTest1(testInput1[16]), 143)
    checkEquals(applyTest1(testInput1[17]), 729)
    checkEquals(applyTest1(testInput1[18]), 819)
    checkEquals(applyTest1(testInput1[19]), 891)
    checkEquals(applyTest1(testInput1[20]), 999)

    val testInput = readInput(true)
    checkEquals(partOne(testInput), 4268)
    checkEquals(partTwo(testInput), 35332647)

    val input = readInput()
    println("Part one: ${partOne(input)}") // 21660
    println("Part two: ${partTwo(input)}") // 41762945
}
