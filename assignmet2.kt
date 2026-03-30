// 1. Using if statements or when statement, create a program to find if given year is leap or not 2. Using if statements check if a given number is ODD or Even
// Research on the looping structures in kotlin, how to create an array in kotlin.


// Creating arrays in kotlin.
// arrayOf(): Creates an array with the specified elements.
// For instance :
// fun main(args: Array<String>) {
//     val names = arrayOf("Volvo", "BMW", "Ford", "Mazda")
//     val numbers = arrayOf(1, 2, 3, 4, 5)

//     println(names[0])
//     println(numbers[3])
// }

// arrayOfNulls(): Creates an array of a given size where all elements are initially null. This is useful if you need to fill the array later.
// val nullableStrings = arrayOfNulls<String?>(5) 
// This creates an Array<String?> of size 5 with all elements set to null.


// emptyArray(): Creates an empty array of a specific type
// val emptyArray = emptyArray<String>()

// Leap years
fun main() {
    val year = 1900

    if(year % 4 == 0 && year % 100 != 0 || year % 400 == 0){
        println("The year $year is a leap year")
    }
    else{
        println("The year $year is not a leap year.")
    }
}

// even and odd numbers
// fun main() {
//     val number = 6

//     if(number % 2 == 0){
//         println("The number $number is an even number.")
//     }
//     else {
//         println("The number $number is an odd number.")
//     }
// }