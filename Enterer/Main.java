import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        int linesPerStory = 7; // Could change this if anyone was to make different prompts with different lines per story.

        List<String> prompts = Files.readAllLines(Paths.get("Prompts.txt")); // Puts every line of every story in Prompts.txt in the "prompts" list.

        // This if is just making sure the Prompts.txt file is empty or not. Incase anyone were to put their own prompts instead of our default.
        if (prompts.isEmpty() || prompts.size() % linesPerStory != 0) {
            System.out.println("There is an issue with Prompts.txt. You need 7 lines per story and no blank spaces between each story.");
        }

    for (int i = 0; i < prompts.size(); i++) { // This if is just making sure every line of the stories in Prompts.txt has a blank space indicator (***)
        if (!prompts.get(i).contains("***")) {
            System.out.println("Prompt line " + (i + 1) + " is missing the blank space indicator (***).");
        }
    }

    // Loads words.txt once.
    Word.loadDictionary();

    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    boolean playAgain = true; // Just fore the while loop to see if the game should continue on multiple rounds.

    while (playAgain) {
        int storyCount = prompts.size() / linesPerStory; // Find how many stories are in our new prompts list.
        int storyNumber = random.nextInt(storyCount); // Picking a random story. nextInt(4) returns 0, 1, 2, or 3. So picking from all possible number of stories.
        int firstLine = storyNumber * linesPerStory; // Finding the stories first line. For our 7 line stories, the possible first lines are 0, 7, 14, 21, and so on.

        List<String> answers = new ArrayList<>(); // new ArrayList to save the 7 answers for the round.
        int currentPlayer = 1;

        for (int i = 0; i < linesPerStory; i++) {
            clearScreen(); // Will clean any previous turns from the terminal.

            System.out.println("Player " + currentPlayer + "'s Turn: ");
            System.out.println();
            System.out.println(prompts.get(firstLine + i)); // Prints the current line of the story.
            System.out.println("Enter a word to replace the *** above: ");

            String word = scanner.nextLine().trim(); // Reads the player's answer, trimming spaces from the beginning or end of the answer.

            while (word.isEmpty() || !Word.isValidWord(word)) { // Makes sure to keep asking the player for a word input if they just press Enter without typing anything intially. Also used the isValidWord method to check if it is in words.txt.
                System.out.println("That word wasn't found. Try another: ");
                word = scanner.nextLine().trim();
            }

            answers.add(word); // Adds the answer to the "answer" list.

            if (currentPlayer == 1) {
                currentPlayer = 2;
            } else currentPlayer = 1;

        }

        clearScreen();
        System.out.println("Mad Lib complete!");
        System.out.println("");

        for (int i = 0; i < linesPerStory; i++) {
            String finishedLine = prompts.get(firstLine + i).replace("***", answers.get(i));
            System.out.println(finishedLine);
        }

        System.out.println("");
        System.out.println("Do you want to play another round? (yes / no)");
        String choice = scanner.nextLine().trim();

        playAgain = choice.equalsIgnoreCase("yes");

    }

    }

        // Used this method a ton above the clear the terminal screen.
    public static void clearScreen() {
        System.out.println("\033[H\033[2J"); // So this mumbo jumbo moves the cursor to the top of the terminal and clears the screen.
        System.out.flush(); // This makes sure that the clearScreen() command is sent to the terminal immediately.
    }
}