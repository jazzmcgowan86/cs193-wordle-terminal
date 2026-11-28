import java.util.Random;
//Stores winning messages to give players a randomized response when they win
//@Author Jazmine McGowan

public class WinningMessages {
    private static final Random random = new Random();

    private static final String[] listOfWordsForOneGuess= {
            "Flawless Victory ", "You're invincible! Or are you?", "Your the smartest person in the world!",
            "PERRRRRRRRRRRRRRFECT!", "SSS rank! Full Combo!", "GREATEST!", "PERFECT!", "TOTAL DOMINATION!",
            "YOU ARE GRAND MASTER!", "Banzai!", "Your powers are exceeding that of reason. Just what are you...?",
            "No one can stop you! You are the champion!"
    };
    private static final String[] listOfWordsGuessGreaterOne = {
            "Hail To The King, Baby! ", "Winners never quit! ", "Almost too easy!",
            "You win! You win!", "That was almost too easy.", "With moves like yours, it's no wonder you won!",
            "Handsome fighters never lose battles.", "Well done.", "What a great match! Thank you.",
            "This time victory is yours, but challenge me again someday!", "Looks like victory is yours!",
            "Congrats, you won! Power! Speed! And weight! Get those and you'll be perfect!",
            "EEEEEEXCELLENT!", "Victory is sweetest when you've known defeat.", "Haha! That was fantastic!",
            "You definitely have the rhythm! I'd love to fight you again some day!",
            "Congrats! You'll have to teach me some of those fancy little tricks you have next time!",
            "You did it!", "That was a good match! You seem to be on top of your game!",
            "The world is full of miracles…", "Victory is yours, but you must remain ever vigilant.",
            "Of course you won. Why would you lose?"
    };

    //Grabs a random message from listOfWordsForOneGuess so it doesn't display the same thing
        //when the player wins
    //Only called when the player guesses the right word in one guess
    public static String getRandomGuessOne() {
        int index = random.nextInt(listOfWordsForOneGuess.length);
        return listOfWordsForOneGuess[index];
    }

    //Grabs a random message from listOfWordsGuessGreaterOne so it doesn't display the same thing
        //when the player wins
    //Only called when the player guesses the right word in more than one guess
    public static String getRandomGuessGreaterOne() {
        int index = random.nextInt(listOfWordsGuessGreaterOne.length);
        return listOfWordsGuessGreaterOne[index];
    }
}
