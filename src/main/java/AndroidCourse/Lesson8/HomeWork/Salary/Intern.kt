package AndroidCourse.Lesson8.HomeWork.Salary

class Intern(name: String, baseSalary: Double) : Employees(name, baseSalary) {
    override fun Salary(): Double = baseSalary
}