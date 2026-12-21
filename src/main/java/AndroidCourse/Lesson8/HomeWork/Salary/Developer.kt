package AndroidCourse.Lesson8.HomeWork.Salary

class Developer(
    name: String,
    baseSalary: Double,
    val overtime: Int,
    val hours: Int,
) : Employees(name, baseSalary) {
    override fun Salary(): Double = baseSalary + overtime * hours
}