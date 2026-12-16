
package question4

fun main() {
    val rectangle = Rectangle(5, 4, "Blue")
    val triangle = Triangle(6, 3, "Red")

    val shapes: List<Shape> = listOf(rectangle, triangle)

    for (shape in shapes) {
        println(shape)
        println("Area: ${shape.getArea()}")
    }
}
