package AndroidCourse.Lesson7.Car.userLogin





fun main() {
    val userData = data("123456","admin")
    val Domain = domain(userData)


    println("1: Login")
    println("2: Password")


    Domain.changePassword(newPassword = userData.password)


    when(readln().trim()) {
        1.toString() -> {
            println("enter login and password")
            val successful = Domain.userLogin(
                           readln(),
                readln())
            println(if (successful) "Login successful" else "Login failed")

        }
         2.toString() -> {
             val changed = Domain.changePassword(readln())

             println(if (changed) "Password changed" else "Password change failed")
         }
    else -> println("Invalid choice")
    }

}