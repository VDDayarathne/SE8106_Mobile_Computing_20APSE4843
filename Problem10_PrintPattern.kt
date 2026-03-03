fun main() {
    val rows = 5
    
    println("Pattern using nested loops:")
    println()
    
    for (i in 1..rows) {
        for (j in 1..i) {
            print("*")
        }
        println()
    }
}
