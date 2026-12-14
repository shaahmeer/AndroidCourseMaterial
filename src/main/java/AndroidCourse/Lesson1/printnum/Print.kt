package AndroidCourse.Lesson1.printnum
//
class Print {
    fun main(args: Array<String>){
        println("enter a numberkotlin ")
        val num = readLine()!!.toInt()
        for (i in num downTo 1){}
        print(num)
    }
}