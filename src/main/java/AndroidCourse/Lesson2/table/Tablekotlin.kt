package AndroidCourse.Lesson2.table

import java.util.*
//

    fun main() {
            Scanner(System.`in`).use { scanner ->
                val n = scanner.nextInt()
                for (i in 1..10) {
                    val product = n.toLong() * i
                    println(n.toString() + " * " + i + " = " + product)
                }
            }
        }


