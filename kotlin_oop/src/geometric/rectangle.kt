package geometric

class Rectangle(
    var width: Double = 1.0,
    var height: Double = 1.0,
    color: String = "White",
    filled: Boolean = false
) : GeometricObject(color, filled) {

    fun area(): Double = width * height

    fun perimeter(): Double = (width + height) * 2

    override fun toString(): String {
        return "width :$width ,height :$height "
    }
}
