// package services;

// import games.*;
// import repository.*;
// import java.util.*;

// public class ActivityService {
//     private ActivityRepository activityRepo;
//     private ProgressRepository progressRepo;

//     public ActivityService(ActivityRepository activityRepo, ProgressRepository progressRepo) {
//         this.activityRepo = activityRepo;
//         this.progressRepo = progressRepo;
//     }

//     public void listActivities() {
//         System.out.println("\nAvailable Activities:");
//         System.out.println("1. Memory Match");
//         System.out.println("2. Word Recall");
//         System.out.println("3. Number Sequence");
//     }

//     public void performActivity(String username, int choice) {
//         int score = 0;
//         String activityName = "";

//         switch (choice) {
//             case 1 -> {
//                 activityName = "Memory Match";
//                 score = new MemoryMatchGame().play(username);
//             }
//             case 2 -> {
//                 activityName = "Word Recall";
//                 score = new WordRecallGame().play(username);
//             }
//             case 3 -> {
//                 activityName = "Number Sequence";
//                 score = new NumberSequenceGame().play(username);
//             }
//             default -> {
//                 System.out.println("Invalid choice!");
//                 return;
//             }
//         }

//         activityRepo.saveActivity(username, activityName, score);
//         System.out.println("Score saved successfully!");
        
//         // ❌ REMOVE THIS LINE IF IT EXISTS:
//         // progRepo.evaluateCognitiveStage(username);
//     }

//     public void showProgress(String username) {
//         activityRepo.showProgress(username); 
//     }
// }
package services;

import games.*;
import repository.*;
import java.util.*;

public class ActivityService {
    private ActivityRepository activityRepo;
    private ProgressRepository progressRepo;

    public ActivityService(ActivityRepository activityRepo, ProgressRepository progressRepo) {
        this.activityRepo = activityRepo;
        this.progressRepo = progressRepo;
    }

    public void listActivities() {
        System.out.println("\nAvailable Activities:");
        System.out.println("1. Memory Match");
        System.out.println("2. Word Recall");
        System.out.println("3. Number Sequence");
    }

    public void performActivity(String username, int choice) {
        int score = 0;
        String activityName = "";

        switch (choice) {
            case 1 -> {
                activityName = "Memory Match";
                score = new MemoryMatchGame().play(username);
            }
            case 2 -> {
                activityName = "Word Recall";
                score = new WordRecallGame().play(username);
            }
            case 3 -> {
                activityName = "Number Sequence";
                score = new NumberSequenceGame().play(username);
            }
            default -> {
                System.out.println("Invalid choice!");
                return;
            }
        }

        // Save to activities table
        activityRepo.saveActivity(username, activityName, score);
        
        // Update cumulative score in progress table
        progressRepo.updateScore(username, score);
        
        System.out.println("Score saved successfully!");
    }

    public void showProgress(String username) {
        activityRepo.showProgress(username);
        //progressRepo.viewProgressTable(username);
    }
}