import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String word;

        Scanner scanner = new Scanner(System.in);
        boolean gameGoing = true;


        while (gameGoing) {
            ReplaceWords();
            System.out.println(prompts.substring(startofStory, startofNextStory));
        }



    }
}