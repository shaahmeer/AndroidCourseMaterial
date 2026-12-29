package AndroidCourse.Lesson10.Homework.Calculator

//Task 1: Division Calculator with Keyboard Input
//The program prompts the user for two numbers and prints the result of the division.
//- If a non-numeric value is entered, display an error message and re-prompt the user (using try/catch NumberFormatException, not toIntOrNull).
//- If the second number is 0, catch the ArithmeticException and prompt the user to enter the divisor again.
//- At the end, the finally block prints "Calculator operation completed."

fun main() {
    try {
        val dividend = readNumber("Enter the first number: ")

        while (true) {
            print("Enter the second number (divisor): ")
            val divisorInput = readLine()

            try {
                val divisor = divisorInput!!.toInt()
                val result = dividend / divisor
                println("Result: $result")
                break
            } catch (e: NumberFormatException) {
                println(" $e Error: Please enter a valid whole number.")
            } catch (e: ArithmeticException) {
                println("$e Error: Cannot divide by zero. Please enter the divisor again.")
            }
        }
    } finally {
        println("Calculator operation completed.")
    }
}

private fun readNumber(prompt: String): Int {
    while (true) {
        print(prompt)
        val input = readLine()

        try {
            return input!!.toInt()
        } catch (e: NumberFormatException) {
            println("$e Error: Please enter a valid whole number.")
        }
    }
}
