package AndroidCourse.Lesson7.StudentandGroup

class Student(val name: String) {

    private var gradeStudents = arrayOf<Int>()

    fun addGrade(grade: Int) {
        if (grade in 1..10) {
            gradeStudents += grade
        } else {
            println("Invalid grade")
        }
    }

    fun average(): Double {
        if (gradeStudents.isEmpty()) {
            return 0.0
        }

        return gradeStudents.sum().toDouble() / gradeStudents.size
    }
}

class Group(val students: Array<Student>) {

    fun best(): Student? {
        if (students.isEmpty()) {
            return null
        }

        var bestStudent = students[0]

        for (student in students) {
            if (student.average() > bestStudent.average()) {
                bestStudent = student
            }
        }

        return bestStudent
    }
}

fun main() {
    val student1 = Student("Ali")
    student1.addGrade(8)
    student1.addGrade(7)
    student1.addGrade(9)

    val student2 = Student("Shahmeer")
    student2.addGrade(10)
    student2.addGrade(9)
    student2.addGrade(8)

    val student3 = Student("Ahmed")
    student3.addGrade(5)
    student3.addGrade(6)
    student3.addGrade(7)

    val group = Group(arrayOf(student1, student2, student3))

    for (student in group.students) {
        println("${student.name}: ${student.average()}")
    }

    val bestStudent = group.best()

    println("Best Student: ${bestStudent?.name}")
    println("Highest Average: ${bestStudent?.average()}")
}