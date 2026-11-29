// Author: Casey Heyrend
// Hangman game in Kotlin
fun main(){ //Creates a function
    while (true){//Repeats while a condition is true
    println("Welcome to Hangman the game!")// Displays text and moves to the next line
    println("\nChoose a category!")

    // Display from the word bank
    val categories = wordBank.keys.toList()

    for ((index, category) in categories.withIndex()){// Loops through items	for each item in the list
        println("${index + 1}. $category") 
    }
    // Exit 
    println("${categories.size + 1}. Exit")

    print("\nEnter your choice: ")

    val choice = readlnOrNull()?.toIntOrNull()//val = Value that cannot be reassigned Can be Changed No
    // Check if the user wants to exit
    if (choice == categories.size + 1) {//Checks a condition and runs the code if true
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
        val playAgain = readlnOrNull()?.lowercase()// Reads user input

        if (playAgain == "y") {
            main() // Restart the game
            return
        } else if (playAgain == "n") {
            println("Thanks for playing! Goodbye!")
            return
        } else {//Runs when the condition isn't true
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
    var attemptsLeft = 6 //var = Variable that can be changed Can be Changed Yes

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