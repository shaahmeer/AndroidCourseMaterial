package AndroidCourse.Lesson10.Exception

fun parseAge(age:String ): Int{

    val ageInt = age.toIntOrNull()?: throw IllegalArgumentException("not number")

    require(ageInt in 0..150){
       "age is immortal"
    }
    return ageInt;


}
fun main(){
    val runProgram = arrayOf("25","abc","-3","200","160")
    var ok = 0
    var bad = 0
    for(age in runProgram){
       try{
         println("parseAge is ${parseAge(age)}")
         ok++
       }catch (e:Exception){
           println(e.message)
           bad++


       }
    }
    println("success rate $ok")
    println("failure rate $bad")

}