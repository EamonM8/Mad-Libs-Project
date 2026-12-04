import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        String word;
        Scanner scanner = new Scanner(System.in);
        boolean gameGoing = true;
        newStory story = new newStory();

        while (gameGoing) {
            story.runTimer(20);
            story.replaceWords();
            System.out.println(story.getPrompts().substring(story.getStartOfStory(), story.getStartOfNextStory()));
        }



    }
}