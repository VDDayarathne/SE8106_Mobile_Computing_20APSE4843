fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    
    var sumOfEven = 0
    
    for (number in numbers) {
        if (number % 2 == 0) {
            sumOfEven += number
        }
    }
    
    println("List of numbers: $numbers")
    println("Sum of even numbers: $sumOfEven")
}
