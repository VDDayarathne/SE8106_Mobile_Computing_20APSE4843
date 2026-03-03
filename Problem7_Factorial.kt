fun main() {
    val number = 5
    var factorial: Long = 1
    
    if (number < 0) {
        println("Factorial is not defined for negative numbers")
        return
    }
    
    for (i in 1..number) {
        factorial *= i
    }
    
    println("Factorial of $number is: $factorial")
    
    // Additional examples
    println("\nFactorials of numbers 0 to 10:")
    for (n in 0..10) {
        var fact: Long = 1
        for (i in 1..n) {
            fact *= i
        }
        println("$n! = $fact")
    }
}
