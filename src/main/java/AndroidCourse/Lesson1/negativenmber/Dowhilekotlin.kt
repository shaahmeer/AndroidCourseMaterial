package AndroidCourse.Lesson1.negativenmber

import java.util.*
//



    fun negative(scanner: Scanner) {
        var num: Int
        do {
            num = scanner.nextInt()
            if (num >= 0) {
                println(num)
            }
        } while (num >= 0)
    }

    fun main(args: Array<String>) {
        val scanner = Scanner(System.`in`)
        negative(scanner)
    }
