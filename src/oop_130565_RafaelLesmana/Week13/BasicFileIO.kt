package oop_130565_RafaelLesmana.Week13

import java.io.File

fun main() {
    println("=== TEST WRITE TEXT ===")
    val file = File("Notes.txt")
    file.writeText("Line 1 : Inisialisasi sistem.\n")
        println("file berhasil dibuat dan ditulis.")

    file.appendText("Line 2 : Menambahkan konfigurasi baru.\n")
        println("Teks berhasil di-append.")

    println("============ TEST READ TEXT ============")
    val fullContent = file.readText()
    println("Membaca sekaligus : \n $fullContent")

    println(" =========== TEST READ LINE ============")
    val lines = file.readLines()
    lines.forEachIndexed { index, line ->
        println("Isi index $index: $line")
    }
}



