package AndroidCourse.Lesson10.Homework.Register

//Task 2: User Registration
//- Define your own exceptions: open class ValidationException and its subclasses: EmptyNameException, WeakPasswordException, InvalidAgeException.
//- The register(name: String, password: String, age: String) function should validate:
//- The name is not empty.
//- The password is at least 8 characters long and contains at least one digit.
//- The age is a number between 14 and 120.
//- Each exception message should clearly indicate what is wrong.
//- In the main function, test with 5 users (using three arrays: names, passwords, ages) and count how many were successfully registered.
//- Catch WeakPasswordException separately and print a helpful message.  Handle all other exceptions with the general ValidationException.

open class ValidationException(message: String) : Exception(message)

class EmptyNameException : ValidationException("Name cannot be empty.")

class WeakPasswordException :
    ValidationException("Password must be at least 8 characters long and contain at least one digit.")

class InvalidAgeException(message: String) : ValidationException(message)

fun register(name: String, password: String, age: String) {
    if (name.isBlank()) {
        throw EmptyNameException()
    }

    if (password.length < 8 || password.none { it.isDigit() }) {
        throw WeakPasswordException()
    }

    val parsedAge = age.toIntOrNull()
        ?: throw InvalidAgeException("Age '$age' must be a valid number.")

    if (parsedAge !in 14..120) {
        throw InvalidAgeException("Age must be between 14 and 120.")
    }
}

fun main() {
    val names = arrayOf("Amina", "", "Bilal", "Sara", "Omar")
    val passwords = arrayOf("welcome123", "strongpass1", "short", "securePass8", "omarsafe4")
    val ages = arrayOf("22", "30", "19", "13", "121")

    var successfulRegistrations = 0

    for (index in names.indices) {
        try {
            register(names[index], passwords[index], ages[index])
            println("${names[index]} registered successfully.")
            successfulRegistrations++
        } catch (e: WeakPasswordException) {
            println("Registration for ${names[index].ifBlank { "user ${index + 1}" }} failed: ${e.message} Please choose a stronger password.")
        } catch (e: ValidationException) {
            println("Registration for ${names[index].ifBlank { "user ${index + 1}" }} failed: ${e.message}")
        }
    }

    println("Successfully registered: $successfulRegistrations of ${names.size}")
}