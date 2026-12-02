import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class LineReader {
    private static String prompts;
    private static int startofStory = 0;
    private static List<String> lines;

    public static void main(String[] args) throws IOException {
        prompts = Files.readString(Path.of("Prompts.txt"));
        lines = new ArrayList<>(prompts.lines().toList());
        ReplaceWords();
    }

    public static void ReplaceWords() {
        Scanner scanner = new Scanner(System.in);
        for (int i = startofStory; i < lines.size(); i++) {
            if (lines.get(i).isEmpty()) {
                startofStory = i + 1;
                return;
            }
            System.out.println("Enter your word: ");
            String word = scanner.nextLine();
            lines.set(i, lines.get(i).replace("***", word));
        }
    }
}

