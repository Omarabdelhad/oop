package people

class Teacher(
    name: String,
    address: String,
    val courses: MutableList<String> = mutableListOf()
) : Person(name, address) {

    val numCourses: Int
        get() = courses.size

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) return false
        courses.add(course)
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) return false
        courses.remove(course)
        return true
    }

    override fun toString(): String {
        return "The Teacher Name Is :$name ,The Teacher Address : $address"
    }
}