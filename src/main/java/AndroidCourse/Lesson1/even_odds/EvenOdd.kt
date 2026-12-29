package AndroidCourse.Lesson1.even_odds
//
class EvenOdd {
    fun  even_odds (num : Int) {
        if (num % 2 == 0) {
            println("Even")
        } else {

            println("Odd")
        }
    }
    fun main(){
        println("Write a number")
        val num = readLine()!!.toInt()
        println(num)

    }

}
