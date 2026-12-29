package AndroidCourse.Lesson1.twointegers

//
fun sum(one: Int, two: Int): Int {
    return one+two
}

fun main(){
 print("enter first number: ")
    val num1= readln().toInt();
    print("enter second number: ")
    val num2= readln().toInt();

    print("Total sume is ${sum(num1,num2)}")

}