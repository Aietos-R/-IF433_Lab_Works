package oop_130565_RafaelLesmana.Week13

import java.io.File

fun main() {
    println("=== TEST WRITE TEXT ===")
    val file = File("Notes.txt")
    file.writeText("Line 1 : Inisialisasi sistem.\n")
    println("file berhasil dibuat dan ditulis.")
}