fun main() {
    val numbers = listOf(23, 45, 12, 89, 34, 67, 5, 99, 42)
    
    if (numbers.isEmpty()) {
        println("The list is empty!")
        return
    }
    
    var maximum = numbers[0]
    
    for (number in numbers) {
        if (number > maximum) {
            maximum = number
        }
    }
    
    println("List of numbers: $numbers")
    println("Maximum number: $maximum")
}
