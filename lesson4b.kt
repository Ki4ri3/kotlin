fun main() {

    fun addition (){
        val number1 = 10
        val number2 = 20
        val sum = number1 + number2

        println("The sum of the numbers is: $sum")
    }
    
    addition()
    println("===================")

    fun multiplication (){
        val value1 = 5
        val value2 = 6
        val value3 = 7
        val product = value1*value2*value3

        println("The product of the numbers is: $product")
    }
    multiplication()

    println("===================")

    fun comparison(){
        val no1 = 5
        val no2 = 10
        if (no1 > no2){
            println("No 1 is greater")
        }
        else{
            println("No 2 is greater")
        }
    }
    comparison()

    println("=======================")

    fun time(){
        val minutes = 179
        val hours = minutes / 60
        val minutesremain = minutes % 60
        println("$hours hours $minutesremain minutes")
    }
    time()
}