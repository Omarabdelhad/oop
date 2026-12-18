package people

open class Person(
    var name: String = "",
    var address: String = ""
) {
    override fun toString(): String {
        return "Name : $name, Address : $address"
    }
}
