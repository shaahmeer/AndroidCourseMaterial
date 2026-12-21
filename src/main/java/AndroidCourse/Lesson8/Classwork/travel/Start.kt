package AndroidCourse.Lesson8.Classwork.travel

import AndroidCourse.Lesson8.Classwork.travel.Travel.Bycycle
import AndroidCourse.Lesson8.Classwork.travel.Travel.Car
import AndroidCourse.Lesson8.Classwork.travel.Travel.Plane

fun main(){
    val transport =arrayOf<Travel>(
        Car("dmitry",50.0),
        Bycycle("shahmeer",66.0),
        Plane("dima ",50.0),
    )
    for(car in transport){
        car.name
        car.speed
        car.info()
        car.move()
    }



}