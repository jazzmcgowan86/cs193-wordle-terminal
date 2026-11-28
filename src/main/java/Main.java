import java.io.IOException;
import java.util.Scanner;
//Main class to run Wordle in Terminal
//@Author Jazmine McGowan

public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_WHITE = "\u001B[37m";
    private static String word;

    //Lets players guess the Wordle of the day 6 times
    //Any input length that is not 5 does not count as an attempt
    static void main(String[] args) {
        try {
            //Retrieves official Wordle of the day from API
            WordleAPI wordleAPI = new WordleAPI();
            word = wordleAPI.getWordleOfTheDay();
        } catch (IOException e) {
            //Stops game if the answer cannot be retrieved
            IO.println("Couldn't retrieve the Wordle of the Day");
            return;
        } catch (InterruptedException e) {
            //Restores the interrupted status that the InterruptedException clears
                //so the code can recognize that the thread was interrupted
            Thread.currentThread().interrupt();
            IO.println("API request was interrupted");
            return;
        }

        IO.println("Guess the 5-Letter Word:");
        Scanner scanner = new Scanner(System.in);
        int tries = 6;
        for (String line = scanner.nextLine(); line != null; line = scanner.nextLine()) {
            if (line.length() != 5) {
                IO.println("Only 5 letters allowed, try again:");
                continue;
            }
            line = line.toUpperCase();
            if (line.equals(word)) {
                if (tries == 6) {
                    IO.println(WinningMessages.getRandomGuessOne());
                    IO.println("You got the Wordle in 1!");
                    return;
                }
                IO.println(WinningMessages.getRandomGuessGreaterOne());
                IO.println("You finished with " + tries + " tries remaining!");
                return;
            } else {
                IO.println("Sorry, not it, you have " + tries + " attempts remaining");
                tries--;
                printWordResult(line);
                if (tries <= 0) {
                    IO.println(LosingMessages.getRandom());
                    IO.println("The word was " + word);
                    return;
                }
            }
        }
    }

    //Prints users guess into different colors to help players narrow down
        //their guess
    //Green means the letter is in a correct position
    //Yellow means the letter is in the word but is not at the right position
    //White means the letter isn't in the word
    private static void printWordResult(String guess) {
        for (int index = 0; index < guess.length(); index++) {
            char currentChar = guess.charAt(index);
            if (currentChar == word.charAt(index)) {
                IO.print(ANSI_GREEN + currentChar + ANSI_RESET);
                continue;
            }
            if (word.indexOf(currentChar) > -1) {
                IO.print(ANSI_YELLOW + currentChar + ANSI_RESET);
                continue;
            }
            IO.print(ANSI_WHITE + currentChar + ANSI_RESET);
        }
        IO.println();
    }
}
