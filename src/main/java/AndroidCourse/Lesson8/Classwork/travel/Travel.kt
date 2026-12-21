package AndroidCourse.Lesson8.Classwork.travel

//Abstract class Transport: name and speed, abstract method move(), and common method info()
//
//Subclasses Car, Bicycle, Plane with implementation of the method
abstract class Travel(val name: String,val speed: Double) {
    abstract fun move()
    fun info(){
        println("$name travel at the speed $speed")
    }


    class Car(name: String,speed: Double) : Travel(name, speed){
        override fun move() {
            println("$name travel at the car $speed")
        }
    }

    class Bycycle(name: String,speed: Double) : Travel(name, speed){
        override fun move() {
            println("$name travel at the speed of : $speed")
        }
    }

    class Plane(name: String,speed: Double) : Travel(name, speed){
        override fun move() {
            println("$name flying at the speed of :  $speed")
        }
    }


}