package AndroidCourse.Lesson8.Classwork.encapsulation

class Person(val name : String) {


    var age : Int = 0
   set(value) {
        if(value > 0){
            field = value
            println("age is update now age is $age")
        }else {
            println("The age is out of range")
        }

    }
    val isAdult: Boolean
        get() = age >= 18
}

fun main(args: Array<String>) {
    val person = Person("Dmitry")
    person.age = 20
    person.age = -5
    println(person.age)
    println(person.isAdult)
}
