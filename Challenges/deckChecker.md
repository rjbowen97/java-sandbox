Since you handled that string manipulation so smoothly, let's step up the difficulty. We'll move away from basic loops and get into data structures and business logic. 

Here is a challenge loosely inspired by trading card games, specifically "singleton" formats like Commander.

---

## The Challenge: The Singleton Deck Validator

You are writing the validation logic for a digital card game. In this specific game mode, players submit a deck of cards to play with, but the rules for deck construction are strict. 

Write a function that evaluates a submitted deck and returns `true` if it is legal, and `false` if it breaks any rules.

### 1. The Requirements
Your function will receive a list of strings, where each string represents the name of a card in the deck (e.g., `List<String> deck`).

To be valid, the deck must pass **all** of the following rules:
* **Exact Size:** The deck must contain exactly 100 cards.
* **The Singleton Rule:** A player may only have **one** copy of any specific card in their deck. 
* **The Basic Land Exception:** There are five special resource cards named exactly `"Plains"`, `"Island"`, `"Swamp"`, `"Mountain"`, and `"Forest"`. The Singleton Rule does not apply to these; a player can have as many copies of these five cards as they want, as long as the total deck size remains 100.

### 2. Test Cases

| Input Description | Expected Output | Reason |
| :--- | :--- | :--- |
| 99 "Plains", 1 "Sol Ring" | `true` | Size is 100, basic lands can have duplicates, only one unique card. |
| 50 "Island", 50 "Mountain" | `true` | Size is 100, basic lands bypass the singleton rule. |
| 98 "Forest", 2 "Llanowar Elves" | `false` | Contains a duplicate of a non-basic land card. |
| 60 "Swamp", 1 "Dark Ritual" | `false` | Deck size is 61, not 100. |

### 3. Level Up (Bonus Goals)
If you want to push your Java skills:
* **The Big $O$:** Try to solve this in $O(N)$ time complexity. You shouldn't need to use nested loops (which would result in $O(N^2)$) to check for duplicates. 
* **The Stream API:** Since you are familiar with modern Java, see if you can write the validation logic entirely within a single Java Stream pipeline without explicitly writing out `for` or `while` loops.

How does this one sound? You can drop your solution whenever you're ready!