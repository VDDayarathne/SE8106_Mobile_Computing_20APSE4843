fun main() {
    val originalList = listOf("Apple", "Banana", "Cherry", "Date", "Elderberry")
    
    val reversedList = mutableListOf<String>()
    
    for (i in originalList.size - 1 downTo 0) {
        reversedList.add(originalList[i])
    }
    
    println("Original list: $originalList")
    println("Reversed list: $reversedList")
}
