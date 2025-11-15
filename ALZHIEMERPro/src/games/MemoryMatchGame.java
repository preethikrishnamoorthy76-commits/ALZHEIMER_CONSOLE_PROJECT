package games;

import java.util.*;

/**
 * Simple Memory Match Game for Alzheimer's Patients
 * Uses ArrayList and Random to generate matching pairs
 * Tracks score based on correct matches
 */
public class MemoryMatchGame {

    private static final String[] SYMBOLS = {"A", "B", "C", "D", "E", "F"}; // can increase difficulty
    private final List<String> cards = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public MemoryMatchGame() {
        // Initialize the card deck with pairs (e.g., A A, B B, etc.)
        for (String symbol : SYMBOLS) {
            cards.add(symbol);
            cards.add(symbol);
        }
        Collections.shuffle(cards); // Randomize the cards
    }

   
   public int play(String username) {
    System.out.println("\n=====================================");
    System.out.println(" Welcome " + username + " to Memory Match Game!");
    System.out.println("=====================================");
    System.out.println("Try to match pairs and test your memory!\n");

    boolean[] revealed = new boolean[cards.size()];
    int attempts = 0;
    int matches = 0;

    while (matches < SYMBOLS.length) {
        displayBoard(revealed);

        System.out.print("Enter first card index (0-" + (cards.size() - 1) + "): ");
        int first = sc.nextInt();

        System.out.print("Enter second card index (0-" + (cards.size() - 1) + "): ");
        int second = sc.nextInt();

        if (first == second || first < 0 || second < 0 || first >= cards.size() || second >= cards.size()) {
            System.out.println(" Invalid input! Try again.\n");
            continue;
        }

        attempts++;
        System.out.println("You flipped: " + cards.get(first) + " and " + cards.get(second));

        if (cards.get(first).equals(cards.get(second))) {
            System.out.println(" Match found!");
            revealed[first] = revealed[second] = true;
            matches++;
        } else {
            System.out.println("Not a match. Try again.");
        }

        System.out.println();
    }

    // 🎯 Improved scoring logic
    int baseScore = SYMBOLS.length * 10; // max 60 points for 6 pairs
    int penalty = Math.max(0, (attempts - SYMBOLS.length) * 2); // only penalize extra tries
    int score = baseScore - penalty;
    if (score < 10) score = 10; // Minimum score for completion

    System.out.println("Congratulations " + username + "! You completed the game!");
    System.out.println("Total Attempts: " + attempts);
    System.out.println("Your Score: " + score + " points\n");

   // System.out.println("[DEBUG] Final Score Calculated: " + score);
    return score;
}


    private void displayBoard(boolean[] revealed) {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < cards.size(); i++) {
            if (revealed[i]) {
                System.out.print("[" + cards.get(i) + "] ");
            } else {
                System.out.print("[*] ");
            }
        }
        System.out.println("\n");
    }
}


