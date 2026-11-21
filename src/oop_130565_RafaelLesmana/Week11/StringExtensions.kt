package oop_130565_RafaelLesmana.Week11

fun String.addGreeting(): String {
    return "Hello $this"
}

fun String.repeatTime(n: Int): String {
    return this.repeat(n)
}

fun String?.isNUllorEmptyCustom(): Boolean {
    return this == null || this.isEmpty()
}