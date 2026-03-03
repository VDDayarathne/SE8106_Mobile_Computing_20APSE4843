fun main() {
    val numbers = listOf(1, 2, 3, 2, 4, 5, 1, 6, 3, 7, 8, 5, 9, 1)
    
    val uniqueNumbers = mutableListOf<Int>()
    
    for (number in numbers) {
        if (number !in uniqueNumbers) {
            uniqueNumbers.add(number)
        }
    }
    
    println("Original list: $numbers")
    println("List without duplicates: $uniqueNumbers")
}
