package oop_130565_RafaelLesmana.Week13

data class Student( val name: String, val age: Int, val gpa: Double) {

    fun Student.toCsv() = "$name,$age,$gpa"

    fun fromCsv(line: String): Student {
        val parts = line.split(",")
        return Student(
            name = parts[0],
            age = parts[1].toInt(),
            gpa = parts[2].toDouble()
        )
    }

}