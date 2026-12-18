import geometric.Rectangle
import people.Student
import people.Teacher
import shapes.Rectangle2
import shapes.Triangle

fun main() {
    val rect = Rectangle(2.0, 3.0, "Red", true)
    println("${rect.area()} / ${rect.perimeter()} / ${rect.color}")

    val student = Student("Omar", "Cairo")
    student.addCourseGrade("Math", 100)
    student.addCourseGrade("Physics", 90)
    student.printGrades()
    println(student.averageGrade())

    val teacher = Teacher("Ali", "Giza")
    println(teacher.addCourse("Math"))
    println(teacher.addCourse("Math"))
    println(teacher.numCourses)

    println(Rectangle(4.0, 5.0, "Blue"))
    println(Triangle("Green", 4, 6))
}