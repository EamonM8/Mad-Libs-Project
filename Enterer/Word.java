import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

public class Word {

    private static Set<String> dictionary = new HashSet<>();
    private String text;


    // Paths.get("words.txt") -- getting the files location
    // readAllLines() -- reads every line from said file
    // dictionary.addAll() -- is dumping all of the words into the dictionary HashSet
    public static void loadDictionary() throws IOException {
        dictionary.addAll(Files.readAllLines(Paths.get("words.txt")));
    }

    public Word(String text) { // text is just the actual word (ex. "apple") of the Word class.
        this.text = text;
    }

    public boolean isValidWord() {
        if (text == null || text.trim().isEmpty()) { // .trim() is basically getting rid of white space. Ex. "   Hello dude.    " --> "Hello dude."
            return false;
        } return dictionary.contains(text.trim().toLowerCase());
    }

    public String toString() {
        return text;
    }
    public void runTimer(int time) {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                System.out.println("Time's up!");
                System.exit(0);
            }
        }, time * 1000);
    }


}
