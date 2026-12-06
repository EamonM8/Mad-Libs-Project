import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;

public class Word {
    
    // A Set will hold the dictionary words and makes it easier to look one up.
    private static final Set<String> dictionary = new HashSet<>(); // Apparrently "final" is making it so you can add more words into the set but can't make dictionary refer to a different set.

    public static void loadDictionary() throws IOException {
        for (String line : Files.readAllLines(Paths.get("Words.txt"))) {
            String word = line.trim().toLowerCase();

            if (!word.isEmpty()) {
                dictionary.add(word);
            }
        }
    }

    public static boolean isValidWord(String text) {
        return dictionary.contains(text.trim().toLowerCase());
    }
}
