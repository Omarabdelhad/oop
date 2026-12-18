package geometric

open class GeometricObject(
    var color: String = "White",
    var filled: Boolean = false
) {
    override fun toString(): String {
        return "The Color IS :$color, Is Filled $filled "
    }
}