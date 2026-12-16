
package question4

class Rectangle(
    var length: Int,
    var width: Int,
    color: String
) : Shape(color) {

    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle: color = $color, length = $length, width = $width, area = ${getArea()}"
    }
}
