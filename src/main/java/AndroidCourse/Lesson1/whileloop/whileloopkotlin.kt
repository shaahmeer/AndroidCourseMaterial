package AndroidCourse.Lesson1.whileloop

class whileloopkotlin {



    object whileloopjava {
        var number: Int = 0

        @JvmStatic
        fun main(args: Array<String>) {

            println("write any number ")
            AndroidCourse.Lesson1.whileloop.whileloopjava.number = readLine()!!.toInt();

            println(AndroidCourse.Lesson1.whileloop.whileloopjava.numcount(AndroidCourse.Lesson1.whileloop.whileloopjava.number))
        }

    }
}