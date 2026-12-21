package AndroidCourse.Lesson8.HomeWork.Salary

import AndroidCourse.Lesson8.HomeWork.Salary.ManagerSalary

//Task 2. Employees.
//Abstract class Employee: name and base salary. The salary can only be changed through a setter with a validation check: it must be greater than zero.
//Abstract method salary().
//Manager: salary + bonus.
//Developer: salary + overtime (hours × hourly rate).
//Intern: only salary.
//Override the toString() method. In the main method, create an array of employees and calculate the total payroll.
abstract class Employees(var name: String,  baseSalary: Double) {
    var baseSalary: Double = baseSalary
        set(value) {
            require(value > 0)
            { "Value must be greater than zero." }
            field = value
        }

    init {
        require(baseSalary > 0) {
            "baseSalary must be greater than zero."
        }
    }

    abstract fun Salary(): Double
    override fun toString(): String {
        return "$name earns %.2f".format(Salary())
    }






}

fun main() {
    val countSalary = arrayListOf<Employees>(
        ManagerSalary("shahmeer", 50000.00, 20000.00),
        Developer("Pasha", 10000.00, 2000, 5),
        Intern("dasha", 20000.00)
    )
    for (employee in countSalary) {
        println(employee)
    }

    val totalPayroll = countSalary.sumOf { it.Salary() }
    println("Total payroll: %.2f".format(totalPayroll))
    }

