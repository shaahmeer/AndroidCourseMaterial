package AndroidCourse.Lesson7.Car.userLogin

class domain(private val data: data) {

    fun userLogin(login: String, password: String): Boolean =
        data.login == login && data.password == password


    fun changePassword(newPassword: String):Boolean{
        if (newPassword.length>6) return false
            data.password = newPassword
        return true
}
    }