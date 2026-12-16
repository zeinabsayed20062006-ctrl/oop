
package question3

class Student(name: String, address: String) : Person(name, address) {

    var numCourses = 0
    val courses = mutableListOf<String>()
    val grades = mutableListOf<Int>()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in grades.indices) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (grades.isEmpty()) {
            return 0.0
        }

        var sum = 0
        for (i in grades) {
            sum += i
        }

        return sum.toDouble() / grades.size
    }

    override fun toString(): String {
        return "Student: $name($address)"
    }
}
