// Author: Casey Heyrend
// Hangman game in Kotlin
fun main(){
    while (true){
    println("Welcome to Hangman the game!")
    println("\nChoose a category!")

    // Display from the word bank
    val categories = wordBank.keys.toList()

    for ((index, category) in categories.withIndex()){
        println("${index + 1}. $category") 
    }
    // Exit 
    println("${categories.size + 1}. Exit")

    print("\nEnter your choice: ")

    val choice = readlnOrNull()?.toIntOrNull()
    // Check if the user wants to exit
    if (choice == categories.size + 1) {
        println("Thanks for playing! Goodbye!")
        return
    }

    if (choice != null && choice in 1..categories.size) {

        val selectedCategory = categories[choice - 1]

        val secretWord = wordBank[selectedCategory]?.random()
        
        if (secretWord != null) {
            println("\nCategory: $selectedCategory")
            println("A random word has been selected!")
        

    playGame(secretWord)
    while (true) {
        print("\nDo you want to play again? (y/n): ")
        val playAgain = readlnOrNull()?.lowercase()

        if (playAgain == "y") {
            main() // Restart the game
            return
        } else if (playAgain == "n") {
            println("Thanks for playing! Goodbye!")
            return
        } else {
            println("Invalid input. Please enter 'y' or 'n'.")
        }
    }
}
        println("\nCategory: $selectedCategory")
        println("A random word has been selected!")
    } else {
        println("Invalid category choice.")
    }
}
}


fun playGame(secretWord: String) {
    val guessedLetters = mutableSetOf<Char>()
    var attemptsLeft = 6

    while (attemptsLeft > 0) {

        // Display the word using all guessed letters
        val displayWord = secretWord.map {
            if (it.lowercaseChar() in guessedLetters) it else '_'
        }.joinToString(" ")

        println("\nWord: $displayWord")
        println("Guessed letters: $guessedLetters")
        println("Attempts left: $attemptsLeft")

        // Check if the player won
        if (!displayWord.contains('_')) {
            println("\nCongratulations! You guessed the word!")
            return
        }

        print("Guess a letter: ")

        val guess = readlnOrNull()?.firstOrNull()?.lowercaseChar()

        if (guess != null && guess.isLetter()) {

            if (guess in guessedLetters) {
                println("You already guessed '$guess'. Try again.")
            } else {
                guessedLetters.add(guess)

                if (secretWord.lowercase().contains(guess)) {
                    println("Good guess!")
                } else {
                    println("Wrong guess!")
                    attemptsLeft--
                }
            }

        } else {
            println("Invalid input. Please enter a letter.")
        }
    }

    println("\nGame over! The word was: $secretWord")
}