// Inheritance => is where properties and behaviours are passed on from one class(parent class) to another class(child class)

open class Animal {
    // properties
    var name = "Name"

    // Behaviours of the animal
    fun walk(){
        println("The animal can walk")
    }
    fun sleep(){
        println("The animal can sleep")
    }
}

// Below class inherits from the super/parent class animal
class Dog : Animal{
    fun bark(){
        println("The dog likes barking....")
    }
}

fun main() {
    // Object
    var myDog = Dog()
    // Accessing the behaviour of a dog
    myDog.bark()
    myDog.sleep()
    myDog.walk()
    
}