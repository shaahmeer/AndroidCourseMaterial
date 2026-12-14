package AndroidCourse.Lesson1.loop

//
fun main() {


        val num12 = readLine()!!.toInt()

        println(Loop.loop1(num12))

        fun loop1(num1: Int): Int {
            for (i in 1..<num1 - 1) {
                println(i)
            }
            return num1
        }


    }
