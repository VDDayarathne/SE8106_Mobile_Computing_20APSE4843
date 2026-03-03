fun main() {
    val secretNumber = (1..10).random()
    var guessedCorrectly = false
    var attempts = 0
    
    println("Welcome to the Number Guessing Game!")
    println("I'm thinking of a number between 1 and 10.")
    println("Try to guess it!\n")
    
    while (!guessedCorrectly) {
        print("Enter your guess: ")
        val input = readLine()
        
        val guess = input?.toIntOrNull()
        
        if (guess == null) {
            println("Please enter a valid number between 1 and 10.")
            continue
        }
        
        if (guess < 1 || guess > 10) {
            println("Please enter a number between 1 and 10.")
            continue
        }
        
        attempts++
        
        when {
            guess < secretNumber -> println("Too low! Try again.")
            guess > secretNumber -> println("Too high! Try again.")
            else -> {
                guessedCorrectly = true
                println("\nCongratulations! You guessed the number $secretNumber correctly!")
                println("It took you $attempts attempt(s).")
            }
        }
    }
}
