package AndroidCourse.Lesson7.StudentandGroup

import AndroidCourse.Lesson2.Grade.Grade

//Student and Group: A student has an array of grades (1-10). addGrade() with validation. average().
// A group has an array of students and a best() method to find the student with the highest average grade.
class Student(val name: String) {
    val gradeStudents = arrayListOf<Int>()
    fun addGrade(grade:Int){
        if(grade in 1..10){
            gradeStudents.add(grade)
        }
    }

    fun averageGrade(): Int{
        if(gradeStudents.isEmpty()){
            return gradeStudents[0]
        }else{
            return gradeStudents[0]/gradeStudents.sum()
        }
    }

//    class Grpup(val students:Array<Student>){
//        fun best(): Student?{
//            if(students.isEmpty()){
//                return null
//            }
//            var student = students[0]
//
//            for(student in students){
//                if (student.averageGrade() > best().averageGrade()){
//                    student = student
//                }
//            }
//        }
//    }

}