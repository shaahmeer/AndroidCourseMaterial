package AndroidCourse.Lesson1.whileloop
//
class Whileloopkotlin {



    object whileloopjava {
        var number: Int = 0

        @JvmStatic
        fun main(args: Array<String>) {

            println("write any number ")
            Whileloopjava.number = readLine()!!.toInt();

            println(Whileloopjava.numcount(Whileloopjava.number))
        }

    }
}