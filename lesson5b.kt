// 
class Circle{
    // Properties
    var radius = 7
    var pi = 22/7

    // Behaviour
    fun circleArea(){
        val areaOfCircle = pi * radius * radius
        println("The area of the circle is: " + areaOfCircle + "square centimeters")
    }

    fun circlePerimeter(){
        val circumference = 2 * pi * radius

        println("The circumference of the circle is: " + circumference + "cm")
    }
}

// rect.area
class Rect{
    // Properties
    var length = 12
    var width = 8

    // Behaviour
    fun rectArea(){
        val areaRect = length * width
        println("The area of the rectangle is: " + areaRect + "square metres")
    }
    fun rectPerimeter(){
        val perimeterRect = 2 * (length + width)
        println("The perimeter of the rectangle is; " + perimeterRect + "metres")
    }

}

fun main() {
    // Object
    var mycircle = Circle()

    mycircle.circleArea

    // 
    var myrect = Rect()

    myrect.areaRect
}