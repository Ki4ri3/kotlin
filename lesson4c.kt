fun main() {
    // Function ith parameters
    // Parameters are inputs that passed aas arguments when invoking a function 
    // Note: For parameters you must specify their data types

    fun greeting(name : String){
        println("Hy $name! How do you feel about the weekend ahead?")
    }
    // when the function is invoked, you passed a given name as an argument
    greeting("Kiarie")
    greeting("Yasmin")
    
    println("==========================")

    fun BMI(weight : Double, height : Double){
        val bmi = weight / (height * height)

        println("The BMI of this person is: $bmi")
    }
    BMI(69.5,1.73)


        println("==========================")

     // Create a function that accepts parameters and checks whether a given number is odd or even
    fun oddeven(number : Int){
        if(number % 2 == 0){
            println("The number is even.")
        }
        else{
            println("The number is odd")
        }
    }
    oddeven(45)

}

// Create a function that accepts parameter that is able to do the convertion of degree celcius into farenhe... 
// Create a function that is able to calculate the compound interest of a person.
// Research on inherintance in kotlin. Come up with an example of a program 