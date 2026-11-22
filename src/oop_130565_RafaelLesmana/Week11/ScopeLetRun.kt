package oop_130565_RafaelLesmana.Week11

fun main() {
    println("=== TEST LET FUNCTION ===")
    val name:String? = "Alexander"

    val length = name?.let{
        println("Name terdeteksi: $it")
        it.length
    }
    println("Panjang nama: $length")
}