fun main() {
    // For Loop => used to execute a block of code/statement a number of times until a condition is met.

    for(number in 1 .. 10){
        println("The count is: $number")
    }

    println("=======================")

    for(count in 50 .. 65 step 1){
        println("You are now at: $count")
    }

    println("==================")

    for(odd in 21 .. 40 step 2){
        println(odd)
    }

    // Even numbers
    for (even in 20 .. 40){
        if(even % 2 == 0){
            println("The number $even is even.")
        }
        else{
            println("The number $even is odd")
        }
    }

    println("=======================")


    for(nos in 1 .. 5){
        val multiple = 5 * nos
        println("The product of 5 * $nos = $multiple")
    }

    println("======================")


    var factorial = 1

    for(i in 1..5){
        factorial = factorial * i
        println(factorial)
    }
    println("Factorial of 5 is $factorial")

}