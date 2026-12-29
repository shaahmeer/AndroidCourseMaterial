package AndroidCourse.Lesson8.HomeWork.Salary

class ManagerSalary(name: String, baseSalary: Double, val bonus: Double) : Employees(name, baseSalary) {
    override fun Salary(): Double = baseSalary + bonus
}

