//package oop_130565_RafaelLesmana.Week13.Challange
//
//import java.io.File
//
//data class Student(val name: String, val age: Int, val major: String, val gpa: Double, val semester: Int, val phone: Int, val email: String, val address: String, val isGraduate: Boolean) {
//    fun Student.toCsv() = "$name,$age,$major,$gpa,$semester,$phone,$email,$address,$isGraduate"
//
//    fun isGraduate(): Boolean {
//        return isGraduate
//    }
//
//    fun fromCsv(csv: String): Student {
//        val parts = csv.split(",")
//        return Student(
//            name = parts[0],
//            age = parts[1].toInt(),
//            major = parts[2],
//            gpa = parts[3].toDouble(),
//            semester = parts[4].toInt(),
//            phone = parts[4].toInt(),
//            email = parts[5],
//            address = parts[6],
//            isGraduate = parts[7].toBoolean()
//        )
//    }
//}
//
//fun isGraduate(student: Student): Boolean {
//    if (student.semester > 8 || student.gpa < 2.0) {
//        return false
//    }
//    return student.isGraduate
//}
//
//fun saveStudents(students: List<Student>, mahasiswa: String) {
//    File(mahasiswa).writeText(students.)
//}
////    fun isEligibleForScholarship(): Boolean {
////        return gpa >= 3.5
////    }
