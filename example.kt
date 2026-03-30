fun main() {
     val counties = arrayOf("Nairobi", "Mombasa", "Kisumu", "Nakuru", "Eldoret", "Machakos", "Kiambu")
    
    for (county in counties) {
        if (index == 0 || index == 2){
            println("${counties[index]}")
        }   
    }
}