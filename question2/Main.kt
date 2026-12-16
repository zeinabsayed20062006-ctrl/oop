
package question2

fun main() {
    val triangle = Triangle(3.0, 4.0, 5.0)
    val rectangle = Rectangle(5.0, 4.0, "Blue", true)

    println(triangle)
    println("Triangle Area: ${triangle.getArea()}")
    println("Triangle Perimeter: ${triangle.getPerimeter()}")

    println(rectangle)
    println("Rectangle Area: ${rectangle.getArea()}")
    println("Rectangle Perimeter: ${rectangle.getPerimeter()}")
}
