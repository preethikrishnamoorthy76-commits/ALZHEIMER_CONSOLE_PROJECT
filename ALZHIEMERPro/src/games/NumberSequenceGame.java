package games;
import java.util.*;
import java.time.LocalDate;

public class NumberSequenceGame {

    private static final Scanner scanner = new Scanner(System.in);

    public int play(String username) {
        System.out.println("\n==================================");
        System.out.println("     NUMBER SEQUENCE GAME");
        System.out.println("==================================");

        // Step 1: Show example animation
        showExample();

        System.out.println("\nNow, let's start your sequence challenge!\n");

        // Step 2: Randomly select a pattern
        Random rand = new Random();
        int choice = rand.nextInt(3); // 0 - multiples, 1 - squares, 2 - even numbers
        int base = rand.nextInt(3) + 2; // random base 2–4 for variety

        int[] sequence = new int[6];
        switch (choice) {
            case 0:
                // Multiples pattern
                for (int i = 0; i < 6; i++) sequence[i] = base * (i + 1);
                System.out.println("Pattern: Multiples of " + base);
                break;
            case 1:
                // Squares pattern
                for (int i = 0; i < 6; i++) sequence[i] = (i + 1) * (i + 1);
                System.out.println("Pattern: Square Numbers");
                break;
            case 2:
                // Even number pattern
                int start = rand.nextInt(5) * 2; // gives only even numbers: 0, 2, 4, 6, 8
                for (int i = 0; i < 6; i++) 
                    sequence[i] = start + (i * 2);

                System.out.println("Pattern: Even Number Sequence"); 
        }

        // Step 3: Show first 3 numbers only
        System.out.print("Sequence shown: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(sequence[i] + " ");
        }
        System.out.println("\n\nEnter the next 3 numbers in the sequence:");

        // Step 4: Get user answers
        int points = 0;
        for (int i = 3; i < 6; i++) {
            System.out.print("Next number: ");
            int ans = scanner.nextInt();
            if (ans == sequence[i]) {
                System.out.println("Correct!");
                points += 2;
            } else {
                System.out.println("Wrong! Correct answer: " + sequence[i]);
            }
        }

        System.out.println("\nYour total score: " + points + "/6");

        
        return points;
    }

    private void showExample() {
        System.out.println("\nExample:");
        try {
            System.out.println("2");
            Thread.sleep(1000);
            System.out.println("*");
            Thread.sleep(1000);
            System.out.println("6");
            Thread.sleep(1000);
            System.out.println("----");
            Thread.sleep(1000);
            System.out.println("12");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Animation interrupted.");
        }
        System.out.println("\nThis was a multiplication example!");
    }
}
