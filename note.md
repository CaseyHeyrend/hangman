# Notes

## Key words
- val = Value that cannot be reassigned Can be Changed No
- var = Variable that can be changed Can be Changed Yes

### Basic Kotlin keywords
Keyword	What it does	Example
- fun	Creates a function	fun startGame()
- val	Creates an unchangeable variable	val name = "Casey"
- var	Creates a changeable variable	var score = 0
- if	Checks a condition	if (score > 0)
- else	Runs when the condition isn't true	else { }
- when	Checks multiple possible choices	when (choice)
- while	Repeats while a condition is true	while (running)
- for	Loops through items	for (word in words)
- class	Creates a class	class Hangman
- return	Sends a value back from a function	return score
- break	Stops a loop	break
- continue	Skips to the next loop	continue
- null	Represents no value	var guess: Char? = null

#### Symbol / Term	Meaning
- String	Text
- Int	Whole numbers
- Double	Decimal numbers
- Boolean	True or false
- Char	A single character
- List	Stores a collection of items
- MutableList	A collection you can modify
- MutableMap	A changeable collection of key-value pairs
- println()	Displays text and moves to the next line
- print()	Displays text without moving to the next line
- readlnOrNull()	Reads user input
- //	Adds a code comment


Don't try to memorize everything at once. I'd learn these in this order:
1. val and var – Variables.
2. String, Int, Boolean, and Char – Data types.
3. print() and println() – Displaying information.
4. if and else – Making decisions.
5. while and for – Repeating code.
6. fun – Creating functions.
7. List and MutableList – Working with collections.
8. class – Organizing your program.

kotlinc main.kt wordbank.kt -include-runtime -d main.jar
java -jar main.jar