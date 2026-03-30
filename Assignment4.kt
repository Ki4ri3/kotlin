import kotlin.math.pow
fun main() {
    // Create a function that accepts parameter that is able to do the convertion of degree celcius into farenheit
    fun conversion(degreescelsius: Double) : Double{
        val tempInFahrenheit = (degreescelsius * (9/5)) + 32

        println(tempInFahrenheit)


    } 
    conversion(32.5)

    // Create a function that is able to calculate the compound interest of a person.
    fun compoundInterest(principle : Int, rateperannum : Int, time : Int,compoundfrequency : Int){
        val rateAsDecimal = rateperannum / 100.0 // Convert the rateperannum percentage to a decimal
        val base = 1.0 + rateAsDecimal / compoundfrequency
        val exponent = compoundfrequency * time
        val amount = principle * base.pow(exponent)

        println("The total amount is: $amount")

    }
    compoundInterest(10000,6,5,4)
}
    // Research on inherintance in kotlin. Come up with an example of a program 
    // Inheritance in Kotlin is a core concept of object-oriented programming (OOP) that allows one class to reuse properties and functions of another class.
    // Inheritance lets one class (called a child or derived class) acquire the properties and behaviors (methods) of another class (called a parent or base class).

// Example in python
//     class Animal:
//     def speak(self):
//         print("Some generic sound")

// class Dog(Animal):  # Dog inherits from Animal
//     def speak(self):
//         print("Bark")

// dog = Dog()
// dog.speak()  # Output: Bark

// Dog inherits from Animal
// It overrides the speak() method (this is called method overriding)
// Method overriding – redefining a parent method

// Single inheritance: One child inherits from one parent
// Multiple inheritance: One child inherits from multiple parents
// Multilevel inheritance: A chain (Grandparent → Parent → Child)
// Hierarchical inheritance: Multiple children inherit from one parent




// //////////////////////////
    
fun main() {

    fun celsiusToFahrenheit(celsius: Double): Double {
    // The formula is F = (C * 9/5) + 32
    // Use floating-point numbers (9.0 / 5.0) to ensure accurate calculation
    return (celsius * 9.0 / 5.0) + 32.0 
}

    val freezingPointCelsius = 0.0
    val freezingPointFahrenheit = celsiusToFahrenheit(freezingPointCelsius)
    println("$freezingPointCelsius degrees Celsius is $freezingPointFahrenheit degrees Fahrenheit")
}

fun main() {
  
//Can you have a function without a function body?
val circle = Circle(5.0)   
 println("Area of circle: ${circle.area()}")
}

// Abstract class with a function that has no body
abstract class Shape {
    abstract fun area(): Double    
}
// Concrete subclass must provide the body
class Circle(private val radius: Double) : Shape() {
    override fun area(): Double {
        return Math.PI * radius * radius
    }
}