class Person{
    // Attributes/xstics/properties of a person
    var name = "Kiarie"
    var age = 19
    var weight = 71
    var height = 

    // Behaviours/actions/doables
    fun walk() {
        println("The person can walk.")
    }

    fun speak(){
        println("The person can speak.")
    }

    fun dance(){
        println("The person can dance")
    }

    fun sing(){
        ("The person can sing well and not just shouting")
    }
}

fun main() {
    // Objects is a real world thing
    // An object is created form a class
    //For us to be able to either access the properties/behaviours of a class we require to have an object.

    // Below we create an object
    var myObject = Person()

    // Below we use the dot separator to access either the function or the properties
    myObject.walk()
    myObject.dance() 
    myObject.sing()

    println("The age of the person is: "+ myObject.age)
}