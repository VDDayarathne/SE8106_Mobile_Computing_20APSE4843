fun main() {
    val numbers = listOf(-5, 10, -3, 7, 2, -8, 15, -1, 20, 0, -12, 8)
    
    var sumOfPositive = 0
    
    for (number in numbers) {
        if (number > 0) {
            sumOfPositive += number
        }
    }
    
    println("List of numbers: $numbers")
    println("Sum of positive numbers: $sumOfPositive")
}
