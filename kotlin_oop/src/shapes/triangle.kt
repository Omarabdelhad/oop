package shapes

class Triangle(
    color: String,
    var base: Int,
    var height: Int
) : Shape(color) {

    override fun getArea(): Double = 0.5 * (base * height)

    override fun toString(): String {
        return "The Triangle Color IS :$color,Area :${getArea()}"
    }
}