package geometric

class Triangle(
    var side1: Double = 1.0,
    var side2: Double = 1.0,
    var side3: Double = 1.0,
    color: String = "White",
    filled: Boolean = false
) : GeometricObject(color, filled) {

    fun area(): Double = 0.5 * side1 * side2

    fun perimeter(): Double = side1 + side2 + side3

    override fun toString(): String {
        return "side1 :$side1 , side2 :$side2 ,side3 :$side3"
    }
}