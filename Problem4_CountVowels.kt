fun main() {
    val inputString = "Hello World! Welcome to Mobile Computing"
    val vowels = "aeiouAEIOU"
    
    var vowelCount = 0
    
    for (char in inputString) {
        if (char in vowels) {
            vowelCount++
        }
    }
    
    println("Input string: \"$inputString\"")
    println("Number of vowels: $vowelCount")
}
