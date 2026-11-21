package oop_130565_RafaelLesmana.Week11

fun main() {
    println("=== TEST EXTENSION FUNCTIONS ===")
    println("Alex".addGreeting())
    println("Hi".repeatTime(3))

    val text: String? = null
    println("Apakah null/empty? ${text.isNullOrEmpty()}")
}