package shapes

class Rectangle2(
    var length: Double,
    var w: Double,
    color: String
) : Shape(color) {

    override fun getArea(): Double = length * w

    override fun toString(): String {
        return "The Rectangle Area :${getArea()}"
    }
}