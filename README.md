# 📝 1v1 Mad Libs Game
**(by Joseph and Eamon)**

1v1 Mad Libs is a game built into the Java terminal for two people. Players take turns providing words for a randomly selected 7 line story, and they then read their completed Mad Lib together.

## 🎮 Overview

The game is built for two people sharing a computer. The terminal shows one unfinished line at a time, so the players won't know what the completed story is until they both finish inputting all the words. The game is also simply and easy to replay.

## 🔄 The Gameplay

1. The game reads stories from `Prompts.txt`.
2. It randomly chooses one of the stories and displays its first line.
3. Player 1 enters a word into the one blank space of said line.
4. The game alternates until all seven lines have been filled.
5. The game takes the full story, fills in the blanks, and prints it for the players.
6. The game then asks if the players want to play again.

The game stores player answers in a list while keeping the original text file storing the story untouched. Each answer will be matched withthe correct line of the story when it is time for the completed story to be revealed.

## 🧩 Format of the Mad Lib Stories

Each story in `Prompts.txt` must have seven consecutive lines by default. Every line needs one "***" to indicate a blank space. There should be no blank lines inbetween stories, because the game uses the line count to find the stories.
If you were adding your own stories with less than or more than 7 lines, you would need to change the value of linesPerStory at the top of `Main.java`. 
    You would also need to edit or remove the default 10 mad lib stories that are built for 7 lines each.

## 📁 Files

```text
Main.java       Runs the game and manages turns.
Word.java       Loads the dictionary (Words.txt) and checks if the answers are valid.
Prompts.txt     Contains the Mad Lib stories.
Words.txt       Contains the dicitonary words, with one word per line.
```

## 🔎 Dictionary Checking

`Word.java` checks for whether a user answer appears in `Words.txt`. It will ignore differences in capitalization. 
It does not check whether a word fits the sentence grammaticaly, as that is up to the players.

## 👉 Example Gameplay

Players take turns entering one word for each blank. Example below: 

```text
Player 1's Turn:
I spilled hot coffee on my boss's *** shirt this morning.
Enter a word to replace the *** above:
red

Player 2's Turn:
Then I tried to *** across the room to hide.
Enter a word to replace the *** above:
dance
```

The players continue alternating until all blanks are filled.

## 💡 Notable Aspects

- A `HashSet` stores the dictionary words. It prevent duplicates and makes it quick to check wether a word is in the massive `Words.txt` file.
- Reading the files can fail, so Java uses `IOException` to indicate such.
- The program trims extra spaces and ignores capitalization when checking user answers.

## ▶️ How to Run

Open the projects terminal and run:

```bash
javac Main.java Word.java
java Main
```

And then the game will begin.
