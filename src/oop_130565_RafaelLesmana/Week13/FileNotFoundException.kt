package oop_130565_RafaelLesmana.Week13

import java.io.File

fun saveStudents(students: List<Student>, path: String) {
    File(path).writeText(students.joinToString("\n") { it.toCsv() })
}

fun loadStudents(path: String): List<Student> {
    return try {
        File(path).readLines().map { fromCsv(it) }
    } catch (e: Exception) {
        println("Error: File tidak ditemukan !")
        emptyList()
    }
}