package AndroidCourse.Lesson8.Classwork.inheritence

open class Animal(val name:String) {
  open   fun makeSound() {
        println("$name is sound.")
    }

    fun eat() {
        println("$name is eating")
    }

}

class Dog() : Animal("puppy")
class Cat(name: String) : Animal(name = "cat"){
    override fun makeSound(){
        println("$name is meow.")
    }
}





fun main(args: Array<String>) {
   val dog = Dog()
    dog.makeSound()
    dog.eat()
    val cat = Cat("pishi")
    cat.makeSound()
    cat.eat()
}