
package question3

fun main() {
    val student = Student("Ali", "Cairo")

    student.addCourseGrade("Kotlin", 90)
    student.addCourseGrade("Java", 80)
    student.addCourseGrade("OOP", 85)

    println(student)
    student.printGrades()
    println("Average: ${student.getAverageGrades()}")
    println("Number of courses: ${student.numCourses}")

    println()

    val teacher = Teacher("Ahmed", "Giza")

    println(teacher)
    println(teacher.addCourse("Kotlin"))
    println(teacher.addCourse("Java"))
    println(teacher.addCourse("Kotlin"))
    println(teacher.removeCourse("Java"))
    println("Courses: ${teacher.courses}")
    println("Number of courses: ${teacher.numCourses}")
}
