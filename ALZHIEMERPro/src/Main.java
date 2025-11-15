import services.*;
import repository.*;
import models.*;
import java.util.Scanner;
import reminder.ReminderManager;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserRepository userRepo = new UserRepository();
        ActivityRepository actRepo = new ActivityRepository();
        ProgressRepository progRepo = new ProgressRepository();

        UserService userService = new UserService(userRepo);
        ActivityService activityService = new ActivityService(actRepo,progRepo);
        ReminderManager reminderManager = new ReminderManager(sc);


        System.out.println("===========================================");
        System.out.println("     WELCOME TO ALZHEIMER CARE APP");
        System.out.println("===========================================");

        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Register User");
            System.out.println("2. Login and Perform Activity");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter username: ");
                    String username = sc.nextLine();
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();
                    System.out.print("Enter full name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    User newUser = new User(username, password, name, age);
                    userService.registerUser(newUser);
                }

                case 2 -> {
                    System.out.print("Enter username: ");
                    String username = sc.nextLine();
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    if (userService.login(username, password)) {
                        progRepo.createProgress(username);
                       // System.out.println(" Login successful! Welcome, " + username + ".");
                        boolean loggedIn = true;

                        while (loggedIn) {
                            System.out.println("\nActivity Menu:");
                            System.out.println("1. View Available Activities");
                            System.out.println("2. Perform Activity");
                            System.out.println("3. Manaege Reminders");
                            System.out.println("4. View Progress");
                            System.out.println("5. Logout");
                            System.out.print("Enter your choice: ");
                            int op = sc.nextInt();
                            sc.nextLine();

                            switch (op) {
                                case 1 -> activityService.listActivities();
                                case 2 -> {
                                    activityService.listActivities();
                                    System.out.print("Enter activity number to perform: ");
                                    int choice = sc.nextInt();
                                    sc.nextLine();
                                    activityService.performActivity(username, choice);
                                    //ActivityService activityService = new ActivityService(actRepo, progRepo);
                                }
                                case 3 -> reminderManager.startReminderMenu();
                                //case 4 -> activityService.showProgress(username);
                                case 4 -> {
                                          activityService.showProgress(username);
                                          progRepo.evaluateCognitiveStage(username); // ✅ shows assessment only here
                                    }

                                case 5 -> {
                                    System.out.println("Logged out successfully.");
                                    loggedIn = false;
                                }
                                default -> System.out.println(" Invalid option, please try again.");
                            }
                        }
                    } else {
                        System.out.println("Invalid credentials. Please try again.");
                    }
                }

                case 3 -> {
                    System.out.println("Thank you for using Alzheimer Care App ");
                    DatabaseConnection.closeConnection();
                    return;
                }

                default -> System.out.println("Invalid input, please try again.");
            }
        }
    }
}
