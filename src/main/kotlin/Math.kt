@file:Suppress("unused")

var primes: MutableList<Boolean> = mutableListOf(true, true)

val Int.isPrime: Boolean
    get() {
        buildPrimes(this)
        return primes[this]
    }

fun buildPrimes(n: Int) {
    if (primes.size > n) return
    primes = MutableList(n + 1) { true }

    for (i in 2 .. n) {
        if (!primes[i]) continue
        for (j in i .. n / i) primes[i * j] = false
    }
}

fun Int.range() = this .. this

fun Int.pow(exponent: Int): Int {
    require(exponent >= 0) { "Exponent must be non-negative, was $exponent" }
    return when (exponent) {
        0 -> 1
        1 -> this
        else -> {
            var result = this
            repeat(exponent - 1) { result *= this }
            result
        }
    }
}

fun Int.sqrt(): Float {
    require(this >= 0) { "Integer must be non-negative, was $this" }
    return kotlin.math.sqrt(toFloat())
}
