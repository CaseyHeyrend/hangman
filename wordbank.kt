import kotlin.collections.listOf
import kotlin.collections.mutableMapOf

// Word bank for the game
// Val for the secret word
// var for the player's score and number of guesses.
val wordBank = mutableMapOf(//A changeable collection of key-value pairs
    "Cookies" to listOf(//Stores a collection of items
        "CHOCOLATECHIP",// 1
        "SUGAR",// 2
        "SNICKERDOO",// 3
        "PEANUTBUTTER",// 4
        "OATMEAL",// 5
        "PUMPKIN",// 6
        "MINT",// 7
        "OREO",// 8
        "SHORTBREAD",// 9
        "FUDGE"// 10
    ),
    "Video Games" to listOf(
        "MINECRAFT",// 1
        "POKEMON",// 2
        "HYTALE",// 3
        "DREAMLIGHT",// 4
        "GTA",// 5
        "NMS",// 6
        "OUTBOUND",// 7
        "SOLARPUNK",// 8
        "STARDEW",// 9
        "MARIO"// 10
    ),
    "Animals" to listOf(
        "TIGER",// 1
        "LION",// 2
        "BEAR",// 3
        "DOG",// 4
        "TURTLE",// 5
        "RABBIT",// 6
        "HORSE",// 7
        "WOLF",// 8
        "OCTOPUS",// 9
        "FERRET"// 10
    ),
    "Food" to listOf(
        "PIZZA",// 1
        "WATERMELON",// 2
        "CUPCAKE",// 3
        "PANCAKES",// 4
        "STRAWBERRY",// 5
        "HUCKLEBERRY",// 6
        "EGGNOG",// 7
        "PUMPKIN",// 8
        "BAGEL",// 9
        "CHEESE"// 10
    ),
    "CSE" to listOf(
        "LOOP",// 1
        "ARRAY",// 2
        "STACK",// 3
        "SYNTAX",// 4
        "BINARY",// 5
        "FUNCTION",// 6
        "KERNEL",// 7
        "BOOLEAN",// 8
        "ALGORITHM",// 9
        "COMPUTER"// 10
    )
)