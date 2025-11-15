package games;

import java.util.*;

public class WordRecallGame {

    public int play(String username) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=========================================");
        System.out.println("          WORD RECALL GAME");
        System.out.println("=========================================");

        // Step 1: Show words
        List<String> words = Arrays.asList("CAT", "DOG", "SUN", "MOON", "CAR");
        System.out.println("\nMemorize these words:");
        for (String w : words) {
            System.out.print(w + "  ");
        }

        // Step 2: Wait few seconds
        try {
            System.out.println("\n\nWait for 5 seconds...");
            Thread.sleep(5000); // 5 seconds
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Step 3: Clear screen (simulate by printing blank lines)
        for (int i = 0; i < 20; i++) {
            System.out.println();
        }

        // Step 4: Ask user to recall words
        System.out.println("Type as many words as you remember (space separated):");
        String userInput = sc.nextLine().toUpperCase();

        // Step 5: Check how many correct
        String[] recalled = userInput.split(" ");
        int correctCount = 0;
        for (String w : recalled) {
            if (words.contains(w.trim())) {
                correctCount++;
            }
        }

        int points = correctCount * 2; // 2 points per correct word
        System.out.println("\nYou recalled " + correctCount + " correct words.");
        System.out.println("You earned " + points + " points!");
        System.out.println("=========================================\n");
        return points;
    }
}

