package people

class Student(
    name: String,
    address: String,
    val courses: MutableList<String> = mutableListOf(),
    val grades: MutableList<Int> = mutableListOf()
) : Person(name, address) {

    val numCourses: Int
        get() = courses.size

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
    }

    fun printGrades() {
        for (i in courses.indices) {
            println("{course : ${courses[i]}, grade : ${grades[i]}}")
        }
    }

    fun averageGrade(): Double {
        if (grades.isEmpty()) return 0.0
        var sum = 0
        for (grade in grades) {
            sum += grade
        }
        return sum.toDouble() / grades.size
    }

    override fun toString(): String {
        return "The Student Name Is :$name ,The Student Address : $address"
    }
}