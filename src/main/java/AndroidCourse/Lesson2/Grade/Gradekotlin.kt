package AndroidCourse.Lesson2.Grade
//

class Gradekotlin {
    fun main() {
        println("enter your score ")
            val score = readLine()!!.toInt()
            if (score < 0 || score > 100) {
                println("enter a correct score from  0 to 100.")
            } else if (score >= 90) {
                println("Grade A")
            } else if (score >= 75) {
                println("Grade B")
            } else if (score >= 50) {
                println("Grade C")
            } else if (score >= 30) {
                println("Grade D")
            } else {
                println("Grade F")
            }
        }
    }
